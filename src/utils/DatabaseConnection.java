package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * Classe de gestion de la connexion à la base de données
 * @author Votre Nom
 * @version 2.0
 */
public class DatabaseConnection {
    
    private static DatabaseConnection instance;
    private Connection connection;
    private final Properties properties;
    
    private static final String CONFIG_FILE = "config/database.properties";
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/gestion_magasin";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";
    private static final String DEFAULT_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private int connectionCount = 0;
    private long lastConnectionTime = 0;
    
    private DatabaseConnection() {
        properties = new Properties();
        loadProperties();
    }
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    private void loadProperties() {
        // Essayer de charger depuis le classpath d'abord
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                properties.load(input);
                System.out.println("✅ Fichier de configuration chargé: " + CONFIG_FILE);
            } else {
                // Essayer de charger depuis le système de fichiers
                File configFile = new File(CONFIG_FILE);
                if (configFile.exists()) {
                    try (FileInputStream fis = new FileInputStream(configFile)) {
                        properties.load(fis);
                        System.out.println("✅ Fichier de configuration chargé depuis: " + configFile.getAbsolutePath());
                    }
                } else {
                    // Utiliser les valeurs par défaut
                    System.out.println("⚠️ Fichier de configuration non trouvé, utilisation des valeurs par défaut");
                    properties.setProperty("db.url", DEFAULT_URL);
                    properties.setProperty("db.user", DEFAULT_USER);
                    properties.setProperty("db.password", DEFAULT_PASSWORD);
                    properties.setProperty("db.driver", DEFAULT_DRIVER);
                    properties.setProperty("db.pool.size", "10");
                    properties.setProperty("db.encoding", "UTF-8");
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Erreur lors du chargement du fichier de configuration: " + e.getMessage());
            // Utiliser les valeurs par défaut en cas d'erreur
            properties.setProperty("db.url", DEFAULT_URL);
            properties.setProperty("db.user", DEFAULT_USER);
            properties.setProperty("db.password", DEFAULT_PASSWORD);
            properties.setProperty("db.driver", DEFAULT_DRIVER);
            properties.setProperty("db.pool.size", "10");
            properties.setProperty("db.encoding", "UTF-8");
        }
    }
    
    public Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                // Charger le driver
                String driver = properties.getProperty("db.driver", DEFAULT_DRIVER);
                try {
                    Class.forName(driver);
                    System.out.println("✅ Driver JDBC chargé: " + driver);
                } catch (ClassNotFoundException e) {
                    throw new SQLException("❌ Driver JDBC non trouvé: " + driver, e);
                }
                
                String url = properties.getProperty("db.url", DEFAULT_URL);
                String user = properties.getProperty("db.user", DEFAULT_USER);
                String password = properties.getProperty("db.password", DEFAULT_PASSWORD);
                String encoding = properties.getProperty("db.encoding", "UTF-8");
                
                // Ajouter les paramètres de connexion
                if (!url.contains("?")) {
                    url += "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
                    url += "&characterEncoding=" + encoding;
                    url += "&useUnicode=true";
                }
                
                System.out.println("🔄 Tentative de connexion à: " + url);
                System.out.println("👤 Utilisateur: " + user);
                
                long startTime = System.currentTimeMillis();
                connection = DriverManager.getConnection(url, user, password);
                long endTime = System.currentTimeMillis();
                
                connection.setAutoCommit(true);
                connectionCount++;
                lastConnectionTime = endTime - startTime;
                
                System.out.println("✅ Connexion établie en " + lastConnectionTime + "ms");
                System.out.println("📊 Statistiques: Connexion #" + connectionCount);
                
                // Configuration de la connexion
                configureConnection();
            } else {
                // Vérifier si la connexion est toujours valide
                if (!connection.isValid(2)) {
                    System.out.println("⚠️ Connexion invalide, tentative de reconnexion...");
                    closeConnection();
                    return getConnection();
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Erreur de connexion: " + e.getMessage());
            System.err.println("🔍 Vérifiez que:");
            System.err.println("   • MySQL est démarré");
            System.err.println("   • La base de données existe");
            System.err.println("   • Les identifiants sont corrects");
            throw e;
        }
        
        return connection;
    }
    
    private void configureConnection() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            // Activer les contraintes de clés étrangères
            stmt.execute("SET FOREIGN_KEY_CHECKS=1");
            
            // Définir l'isolation des transactions
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            
            // Définir le charset
            stmt.execute("SET NAMES 'utf8mb4'");
            
            System.out.println("⚙️ Configuration de la connexion appliquée");
        }
    }
    
    public void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    System.out.println("🔌 Connexion fermée");
                }
            } catch (SQLException e) {
                System.err.println("❌ Erreur lors de la fermeture: " + e.getMessage());
            } finally {
                connection = null;
            }
        }
    }
    
    public boolean testConnection() {
        try {
            Connection conn = getConnection();
            boolean isValid = conn != null && !conn.isClosed() && conn.isValid(2);
            
            if (isValid) {
                System.out.println("✅ Test de connexion réussi");
                
                // Tester une requête simple
                try (var stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT VERSION() as version")) {
                    if (rs.next()) {
                        System.out.println("📊 Version MySQL: " + rs.getString("version"));
                    }
                }
                
                // Vérifier si la base de données existe
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT DATABASE() as db")) {
                    if (rs.next()) {
                        System.out.println("🗄️ Base de données: " + rs.getString("db"));
                    }
                }
                
            } else {
                System.err.println("❌ Test de connexion échoué");
            }
            
            return isValid;
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors du test: " + e.getMessage());
            return false;
        }
    }
    
    public void beginTransaction() throws SQLException {
        Connection conn = getConnection();
        if (conn != null && !conn.isClosed()) {
            conn.setAutoCommit(false);
            System.out.println("🔄 Transaction démarrée");
        } else {
            throw new SQLException("Pas de connexion active");
        }
    }
    
    public void commitTransaction() throws SQLException {
        Connection conn = getConnection();
        if (conn != null && !conn.isClosed()) {
            conn.commit();
            conn.setAutoCommit(true);
            System.out.println("✅ Transaction validée");
        } else {
            throw new SQLException("Pas de connexion active");
        }
    }
    
    public void rollbackTransaction() throws SQLException {
        Connection conn = getConnection();
        if (conn != null && !conn.isClosed()) {
            conn.rollback();
            conn.setAutoCommit(true);
            System.out.println("↩️ Transaction annulée");
        } else {
            throw new SQLException("Pas de connexion active");
        }
    }
    
    public boolean executeScript(String scriptPath) {
        try {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            
            // Lire le fichier SQL
            StringBuilder script = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(scriptPath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    script.append(line).append("\n");
                }
            }
            
            // Exécuter le script
            String[] commands = script.toString().split(";");
            for (String command : commands) {
                if (!command.trim().isEmpty()) {
                    stmt.execute(command.trim());
                }
            }
            
            System.out.println("✅ Script exécuté: " + scriptPath);
            return true;
            
        } catch (IOException | SQLException e) {
            System.err.println("❌ Erreur d'exécution du script: " + e.getMessage());
            return false;
        }
    }
    
    public void getConnectionInfo() {
        try {
            Connection conn = getConnection();
            DatabaseMetaData metaData = conn.getMetaData();
            
            System.out.println("\n=== INFORMATIONS DE CONNEXION ===");
            System.out.println("SGBD: " + metaData.getDatabaseProductName());
            System.out.println("Version: " + metaData.getDatabaseProductVersion());
            System.out.println("Driver: " + metaData.getDriverName());
            System.out.println("Version driver: " + metaData.getDriverVersion());
            System.out.println("URL: " + metaData.getURL());
            System.out.println("Utilisateur: " + metaData.getUserName());
            System.out.println("Transactions supportées: " + metaData.supportsTransactions());
            System.out.println("Niveau d'isolation: " + conn.getTransactionIsolation());
            System.out.println("================================\n");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur d'obtention des informations: " + e.getMessage());
        }
    }
    
    // Méthodes utilitaires pour fermer les ressources
    public static void close(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                System.err.println("❌ Erreur fermeture ResultSet: " + e.getMessage());
            }
        }
    }
    
    public static void close(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                System.err.println("❌ Erreur fermeture Statement: " + e.getMessage());
            }
        }
    }
    
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("❌ Erreur fermeture Connection: " + e.getMessage());
            }
        }
    }
    
    public static void close(ResultSet rs, Statement stmt) {
        close(rs);
        close(stmt);
    }
    
    public static void close(Statement stmt, Connection conn) {
        close(stmt);
        close(conn);
    }
    
    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        close(rs);
        close(stmt);
        close(conn);
    }
    
    // Getters
    public int getConnectionCount() {
        return connectionCount;
    }
    
    public long getLastConnectionTime() {
        return lastConnectionTime;
    }
    
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(1);
        } catch (SQLException e) {
            return false;
        }
    }

    public Properties getProperties() {
        return properties;
    }
}