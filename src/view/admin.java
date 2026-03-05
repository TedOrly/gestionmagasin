package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.UIManager;

/**
 * Interface principale de l'application après connexion
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 7.0
 */
public class admin extends JFrame {
    
    // Palette de couleurs professionnelle - Thème moderne
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);      // Bleu vif
    private static final Color PRIMARY_LIGHT = new Color(93, 173, 226);      // Bleu clair
    private static final Color PRIMARY_DARK = new Color(41, 128, 185);       // Bleu foncé
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);      // Gris anthracite
    private static final Color SECONDARY_LIGHT = new Color(52, 73, 94);      // Gris clair
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);       // Vert
    private static final Color ACCENT_LIGHT = new Color(88, 214, 141);       // Vert clair
    private static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Vert succès
    private static final Color WARNING_COLOR = new Color(241, 196, 15);      // Jaune
    private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Rouge
    private static final Color INFO_COLOR = new Color(52, 152, 219);         // Bleu info
    
    // Couleurs de fond
    private static final Color MENU_BACKGROUND = new Color(30, 39, 46);      // Fond menu très sombre
    private static final Color MENU_HOVER = new Color(52, 73, 94);           // Survol menu
    private static final Color CONTENT_BACKGROUND = new Color(236, 240, 241); // Fond contenu gris très clair
    private static final Color CARD_BACKGROUND = Color.WHITE;                // Fond cartes
    private static final Color PANEL_BACKGROUND = new Color(245, 245, 245);  // Fond panneaux
    
    // Couleurs de texte
    private static final Color TEXT_PRIMARY = new Color(44, 62, 80);         // Texte principal
    private static final Color TEXT_SECONDARY = new Color(127, 140, 141);    // Texte secondaire
    private static final Color TEXT_WHITE = Color.WHITE;                     // Texte blanc
    private static final Color TEXT_MUTED = new Color(189, 195, 199);        // Texte grisé
    
    // Couleurs de bordure
    private static final Color BORDER_LIGHT = new Color(220, 220, 220);      // Bordure claire
    private static final Color BORDER_DARK = new Color(150, 150, 150);       // Bordure foncée
    
    // Polices élégantes
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font SUBTITLE_FONT = new Font("Segoe UI Light", Font.PLAIN, 16);
    private static final Font MENU_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font MENU_FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font CARD_TITLE_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font CARD_VALUE_FONT = new Font("Segoe UI Semibold", Font.BOLD, 18);
    private static final Font STATUS_FONT = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 12);

    // Getters pour les panels
    public static Color getPRIMARY_DARK() { return PRIMARY_DARK; }
    public static Color getSECONDARY_COLOR() { return SECONDARY_COLOR; }
    public static Color getACCENT_COLOR() { return ACCENT_COLOR; }
    public static Color getDANGER_COLOR() { return DANGER_COLOR; }
    public static Color getCARD_BACKGROUND() { return CARD_BACKGROUND; }
    public static Color getBORDER_COLOR() { return BORDER_LIGHT; }
    public static Font getTITLE_FONT() { return TITLE_FONT; }
    public static Font getCARD_TITLE_FONT() { return CARD_TITLE_FONT; }
    public static Font getCARD_VALUE_FONT() { return CARD_VALUE_FONT; }
    public static Color getPrimaryColor() { return PRIMARY_COLOR; }
    public static Color getMenuBackground() { return MENU_BACKGROUND; }
    public static Color getTextColor() { return TEXT_PRIMARY; }
    public static Color getSuccessColor() { return SUCCESS_COLOR; }
    public static Color getWarningColor() { return WARNING_COLOR; }
    public static Font getMenuFont() { return MENU_FONT; }
    
    // Informations utilisateur
    private final String username;
    private final String role;
    @SuppressWarnings("unused")
    private final LocalDateTime loginTime;
    
    // Composants UI
    private JLabel timeLabel;
    private JLabel dateLabel;
    private JLabel notificationLabel;
    private Timer clockTimer;
    private CardLayout cardLayout;
    private JPanel contentPanel;
    
    public admin(final String username, final String role) {
        this.username = username;
        this.role = role;
        this.loginTime = LocalDateTime.now();
        
        setupLookAndFeel();
        initComponents();
        setupWindow();
        startClock();
        showWelcomeNotification();
    }
    
    private void setupLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Personnalisation des couleurs par défaut
            UIManager.put("Button.background", PRIMARY_COLOR);
            UIManager.put("Button.foreground", TEXT_WHITE);
            UIManager.put("Button.font", BUTTON_FONT);
            UIManager.put("Button.border", BorderFactory.createEmptyBorder(8, 15, 8, 15));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void initComponents() {
        setTitle("Gestion de Magasin - Tableau de bord");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1600, 950);
        setMinimumSize(new Dimension(1500, 700));
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 1600, 950, 40, 40));
        
        // Layout principal
        setLayout(new BorderLayout());
        
        // Barre de titre personnalisée
        add(createTitleBar(), BorderLayout.NORTH);
        
        // Panneau principal avec menu latéral et contenu
        final JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(CONTENT_BACKGROUND);
        
        // Menu latéral
        mainPanel.add(createSidebar(), BorderLayout.WEST);
        
        // Zone de contenu principale
        final JPanel contentContainer = new JPanel(new BorderLayout());
        contentContainer.setBackground(CONTENT_BACKGROUND);
        
        // Zone de contenu principale
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
        contentPanel.setBackground(CONTENT_BACKGROUND);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Ajouter les différentes vues
        contentPanel.add(createDashboardView(), "DASHBOARD");
        contentPanel.add(new ProductsPanel(this, username, role), "PRODUCTS");
        contentPanel.add(new CategoriesPanel(this, username, role), "CATEGORIES");
        contentPanel.add(new SuppliersPanel(this, username, role), "SUPPLIERS");
        contentPanel.add(new StockPanel(this, username, role), "STOCK");
        contentPanel.add(new SalesPanel(this, username, role), "SALES");
        contentPanel.add(new InvoicesPanel(this, username, role), "INVOICES");
        contentPanel.add(new CustomersPanel(this, username, role), "CUSTOMERS");
        contentPanel.add(new ReportsPanel(this, username, role), "REPORTS");
        contentPanel.add(new UsersPanel(this, username, role), "USERS");
        contentPanel.add(new SettingsPanel(this, username, role), "SETTINGS");
        
        contentContainer.add(contentPanel, BorderLayout.CENTER);
        
        // Barre de statut
        contentContainer.add(createStatusBar(), BorderLayout.SOUTH);
        
        mainPanel.add(contentContainer, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createTitleBar() {
        final JPanel titleBar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dégradé pour la barre de titre
                GradientPaint gradient = new GradientPaint(0, 0, MENU_BACKGROUND, 
                                                          getWidth(), 0, SECONDARY_COLOR);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        
        titleBar.setPreferredSize(new Dimension(getWidth(), 60));
        titleBar.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        
        // Logo et titre
        final JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 15));
        leftPanel.setOpaque(false);
        
        final JLabel iconLabel = new JLabel("🏬");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        iconLabel.setForeground(PRIMARY_COLOR);
        
        final JLabel titleLabel = new JLabel("GESTION MAGASIN");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_WHITE);
        
        final JLabel versionBadge = new JLabel("v7.0");
        versionBadge.setFont(new Font("Segoe UI", Font.BOLD, 10));
        versionBadge.setForeground(TEXT_WHITE);
        versionBadge.setBackground(PRIMARY_COLOR);
        versionBadge.setOpaque(true);
        versionBadge.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1, true),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        
        leftPanel.add(iconLabel);
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createHorizontalStrut(10));
        leftPanel.add(versionBadge);
        
        // Centre - horloge
        final JPanel clockPanel = new JPanel(new GridLayout(2, 1));
        clockPanel.setOpaque(false);
        
        timeLabel = new JLabel("", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        timeLabel.setForeground(TEXT_WHITE);
        
        dateLabel = new JLabel("", SwingConstants.CENTER);
        dateLabel.setFont(new Font("Segoe UI Light", Font.PLAIN, 12));
        dateLabel.setForeground(new Color(255, 255, 255, 180));
        
        clockPanel.add(timeLabel);
        clockPanel.add(dateLabel);
        
        // Droite - profil utilisateur
        final JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 12));
        rightPanel.setOpaque(false);
        
        // Badge de rôle
        final JPanel roleBadge = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 2));
        roleBadge.setBackground(getRoleColor(role));
        roleBadge.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1, true),
            BorderFactory.createEmptyBorder(2, 10, 2, 10)
        ));
        
        final JLabel roleIcon = new JLabel(getRoleIcon(role));
        roleIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 12));
        roleIcon.setForeground(TEXT_WHITE);
        
        final JLabel roleLabel = new JLabel(role);
        roleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        roleLabel.setForeground(TEXT_WHITE);
        
        roleBadge.add(roleIcon);
        roleBadge.add(roleLabel);
        
        // Informations utilisateur
        final JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        userInfoPanel.setOpaque(false);
        
        final JLabel userAvatar = new JLabel("👤");
        userAvatar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        userAvatar.setForeground(TEXT_WHITE);
        
        final JLabel userNameLabel = new JLabel(username);
        userNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userNameLabel.setForeground(TEXT_WHITE);
        
        userInfoPanel.add(userAvatar);
        userInfoPanel.add(userNameLabel);
        
        final JButton logoutBtn = createIconButton("🚪", "Déconnexion", e -> logout());
        
        rightPanel.add(roleBadge);
        rightPanel.add(userInfoPanel);
        rightPanel.add(logoutBtn);
        
        titleBar.add(leftPanel, BorderLayout.WEST);
        titleBar.add(clockPanel, BorderLayout.CENTER);
        titleBar.add(rightPanel, BorderLayout.EAST);
        
        // Permettre le déplacement de la fenêtre
        final MouseAdapter ma = new MouseAdapter() {
            private Point startPoint;
            
            @Override
            public void mousePressed(final MouseEvent e) {
                startPoint = e.getPoint();
            }
            
            @Override
            public void mouseDragged(final MouseEvent e) {
                final Point currentPoint = e.getLocationOnScreen();
                setLocation(currentPoint.x - startPoint.x, currentPoint.y - startPoint.y);
            }
        };
        
        titleBar.addMouseListener(ma);
        titleBar.addMouseMotionListener(ma);
        
        return titleBar;
    }
    
    private JPanel createSidebar() {
        final JPanel sidebar = new JPanel();
        sidebar.setBackground(MENU_BACKGROUND);
        sidebar.setPreferredSize(new Dimension(260, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));
        
        // Profil utilisateur amélioré
        final JPanel profilePanel = createEnhancedProfilePanel();
        sidebar.add(profilePanel);
        sidebar.add(Box.createVerticalStrut(25));
        
        // Titre de section avec indicateur
        sidebar.add(createSectionHeader("MENU PRINCIPAL"));
        sidebar.add(Box.createVerticalStrut(5));
        
        // Menu items
        final MenuItem[] menuItems = {
            new MenuItem("📊", "Tableau de bord", "DASHBOARD", true),
            new MenuItem("📦", "Produits", "PRODUCTS", false),
            new MenuItem("🏷️", "Catégories", "CATEGORIES", false),
            new MenuItem("🚚", "Fournisseurs", "SUPPLIERS", false),
            new MenuItem("📈", "Stock", "STOCK", false),
            new MenuItem("🛒", "Ventes", "SALES", false),
            new MenuItem("🧾", "Factures", "INVOICES", false),
            new MenuItem("👥", "Clients", "CUSTOMERS", false),
            new MenuItem("📑", "Rapports", "REPORTS", false)
        };
        
        for (MenuItem item : menuItems) {
            final JButton menuBtn = createEnhancedMenuButton(item.icon, item.text, item.actionCommand, item.isActive);
            sidebar.add(menuBtn);
            sidebar.add(Box.createVerticalStrut(2));
        }
        
        sidebar.add(Box.createVerticalStrut(20));
        
        // Séparateur élégant
        sidebar.add(createElegantSeparator());
        
        sidebar.add(Box.createVerticalStrut(20));
        
        // Section administration
        sidebar.add(createSectionHeader("ADMINISTRATION"));
        sidebar.add(Box.createVerticalStrut(5));
        
        final MenuItem[] adminItems = {
            new MenuItem("⚙️", "Utilisateurs", "USERS", role.equals("ADMINISTRATEUR")),
            new MenuItem("🔧", "Paramètres", "SETTINGS", true),
            new MenuItem("❓", "Aide", "HELP", true)
        };
        
        for (MenuItem item : adminItems) {
            if (item.actionCommand.equals("USERS") && !role.equals("ADMINISTRATEUR")) {
                continue; // Cacher le menu utilisateurs pour les non-admins
            }
            final JButton menuBtn = createEnhancedMenuButton(item.icon, item.text, item.actionCommand, item.isActive);
            sidebar.add(menuBtn);
            sidebar.add(Box.createVerticalStrut(2));
        }
        
        sidebar.add(Box.createVerticalGlue());
        
        // Footer avec info système
        sidebar.add(createSystemInfoPanel());
        
        return sidebar;
    }
    
    private JPanel createEnhancedProfilePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(230, 70));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Avatar avec cercle
        JPanel avatarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Cercle de fond
                g2d.setColor(PRIMARY_COLOR);
                g2d.fillOval(0, 0, 50, 50);
                
                // Ombre légère
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.drawOval(0, 0, 50, 50);
                
                g2d.dispose();
            }
        };
        avatarPanel.setPreferredSize(new Dimension(50, 50));
        avatarPanel.setOpaque(false);
        
        JLabel avatarLabel = new JLabel("👤", SwingConstants.CENTER);
        avatarLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        avatarLabel.setForeground(Color.WHITE);
        avatarPanel.setLayout(new BorderLayout());
        avatarPanel.add(avatarLabel, BorderLayout.CENTER);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        textPanel.setOpaque(false);
        
        JLabel nameLabel = new JLabel(username);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(TEXT_WHITE);
        
        JLabel roleLabel = new JLabel(role);
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        roleLabel.setForeground(TEXT_MUTED);
        
        textPanel.add(nameLabel);
        textPanel.add(roleLabel);
        
        panel.add(avatarPanel, BorderLayout.WEST);
        panel.add(textPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JLabel createSectionHeader(String title) {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setForeground(TEXT_MUTED);
        label.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    private JSeparator createElegantSeparator() {
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(255, 255, 255, 20));
        separator.setMaximumSize(new Dimension(230, 1));
        separator.setAlignmentX(Component.LEFT_ALIGNMENT);
        return separator;
    }
    
    private JPanel createSystemInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 5, 0, 5));
        
        JLabel memoryLabel = new JLabel("💾 RAM: " + getMemoryUsage());
        memoryLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        memoryLabel.setForeground(TEXT_MUTED);
        
        JLabel timeLabel = new JLabel("⏱️ Session: " + getSessionDuration());
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        timeLabel.setForeground(TEXT_MUTED);
        
        panel.add(memoryLabel);
        panel.add(timeLabel);
        
        // Mise à jour périodique
        Timer timer = new Timer(5000, e -> {
            memoryLabel.setText("💾 RAM: " + getMemoryUsage());
            timeLabel.setText("⏱️ Session: " + getSessionDuration());
        });
        timer.start();
        
        return panel;
    }
    
    private String getMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024;
        long totalMemory = runtime.totalMemory() / 1024 / 1024;
        return usedMemory + "MB/" + totalMemory + "MB";
    }
    
    private String getSessionDuration() {
        long minutes = java.time.Duration.between(loginTime, LocalDateTime.now()).toMinutes();
        if (minutes < 60) {
            return minutes + " min";
        } else {
            long hours = minutes / 60;
            long mins = minutes % 60;
            return hours + "h " + mins + "min";
        }
    }
    
    private Color getRoleColor(String role) {
        switch (role) {
            case "ADMINISTRATEUR": return DANGER_COLOR;
            case "GERANT": return WARNING_COLOR;
            case "CAISSIER": return SUCCESS_COLOR;
            default: return PRIMARY_COLOR;
        }
    }
    
    private String getRoleIcon(String role) {
        switch (role) {
            case "ADMINISTRATEUR": return "👑";
            case "GERANT": return "⭐";
            case "CAISSIER": return "💳";
            default: return "👤";
        }
    }
    
    private JPanel createProfilePanel() {
        final JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(220, 50));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        final JLabel avatarLabel = new JLabel("👤");
        avatarLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        avatarLabel.setForeground(Color.WHITE);
        
        final JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        
        final JLabel nameLabel = new JLabel(username);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nameLabel.setForeground(Color.WHITE);
        
        final JLabel roleLabel = new JLabel(role);
        roleLabel.setFont(new Font("Segoe UI Light", Font.PLAIN, 10));
        roleLabel.setForeground(new Color(255, 255, 255, 200));
        
        textPanel.add(nameLabel);
        textPanel.add(roleLabel);
        
        panel.add(avatarLabel);
        panel.add(textPanel);
        
        return panel;
    }
    
    private JButton createMenuButton(final String icon, final String text, final String actionCommand) {
        final JButton button = new JButton(icon + "  " + text);
        button.setFont(MENU_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(MENU_BACKGROUND);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(220, 35));
        button.setPreferredSize(new Dimension(220, 35));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(final MouseEvent e) {
                button.setContentAreaFilled(true);
                button.setBackground(PRIMARY_COLOR);
            }
            
            @Override
            public void mouseExited(final MouseEvent e) {
                button.setContentAreaFilled(false);
            }
        });
        
        button.addActionListener(e -> {
            if (!actionCommand.equals("HELP")) {
                cardLayout.show(contentPanel, actionCommand);
                showNotification("Module " + text + " ouvert", PRIMARY_COLOR);
            } else {
                showHelp();
            }
        });
        
        return button;
    }
    
    private JButton createEnhancedMenuButton(final String icon, final String text, final String actionCommand, boolean active) {
        final JButton button = new JButton(icon + "  " + text);
        button.setFont(active ? MENU_FONT_BOLD : MENU_FONT);
        button.setForeground(active ? PRIMARY_COLOR : TEXT_WHITE);
        button.setBackground(MENU_BACKGROUND);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(230, 40));
        button.setPreferredSize(new Dimension(230, 40));
        
        if (active) {
            button.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, PRIMARY_COLOR));
        }
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(final MouseEvent e) {
                button.setContentAreaFilled(true);
                button.setBackground(MENU_HOVER);
                if (!active) {
                    button.setForeground(PRIMARY_LIGHT);
                }
            }
            
            @Override
            public void mouseExited(final MouseEvent e) {
                button.setContentAreaFilled(false);
                if (!active) {
                    button.setForeground(TEXT_WHITE);
                }
            }
        });
        
        button.addActionListener(e -> {
            if (!actionCommand.equals("HELP")) {
                cardLayout.show(contentPanel, actionCommand);
                showNotification("Module " + text + " ouvert", PRIMARY_COLOR);
            } else {
                showHelp();
            }
        });
        
        return button;
    }
    
    private JPanel createDashboardView() {
        return new DashboardPanel(this, username, role);
    }
    
    private JPanel createStatusBar() {
        final JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(240, 240, 240));
        statusBar.setPreferredSize(new Dimension(getWidth(), 35));
        statusBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_LIGHT),
            BorderFactory.createEmptyBorder(0, 15, 0, 15)
        ));
        
        final JPanel leftStatus = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        leftStatus.setOpaque(false);
        
        final JLabel statusIcon = new JLabel("●");
        statusIcon.setForeground(SUCCESS_COLOR);
        statusIcon.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        
        final JLabel statusText = new JLabel("Connecté en tant que " + username + " (" + role + ")");
        statusText.setForeground(TEXT_PRIMARY);
        statusText.setFont(STATUS_FONT);
        
        leftStatus.add(statusIcon);
        leftStatus.add(statusText);
        
        // Indicateurs de performance
        final JPanel centerStatus = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 8));
        centerStatus.setOpaque(false);
        
        notificationLabel = new JLabel(" ");
        notificationLabel.setForeground(PRIMARY_COLOR);
        notificationLabel.setFont(STATUS_FONT);
        
        centerStatus.add(notificationLabel);
        
        final JPanel rightStatus = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
        rightStatus.setOpaque(false);
        
        final JLabel dbStatus = new JLabel("🟢 DB Connectée");
        dbStatus.setForeground(SUCCESS_COLOR);
        dbStatus.setFont(STATUS_FONT);
        
        final JLabel versionLabel = new JLabel("Version 7.0.0");
        versionLabel.setForeground(TEXT_SECONDARY);
        versionLabel.setFont(STATUS_FONT);
        
        rightStatus.add(dbStatus);
        rightStatus.add(versionLabel);
        
        statusBar.add(leftStatus, BorderLayout.WEST);
        statusBar.add(centerStatus, BorderLayout.CENTER);
        statusBar.add(rightStatus, BorderLayout.EAST);
        
        return statusBar;
    }
    
    private void setupWindow() {
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                confirmExit();
            }
        });
    }
    
    private void startClock() {
        clockTimer = new Timer(1000, e -> {
            final LocalDateTime now = LocalDateTime.now();
            timeLabel.setText(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            dateLabel.setText(now.format(DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy")));
        });
        clockTimer.start();
    }
    
    private void showWelcomeNotification() {
        final String message = "Bienvenue " + username + " !";
        showNotification(message, SUCCESS_COLOR);
    }
    
    public void showNotification(final String message, final Color color) {
        notificationLabel.setText("🔔 " + message);
        notificationLabel.setForeground(color);
        
        final Timer timer = new Timer(4000, e -> {
            notificationLabel.setText(" ");
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    private void showHelp() {
        String helpMessage = """
            <html>
            <div style='font-family: Segoe UI; padding: 20px;'>
                <h2 style='color: #3498db; margin-bottom: 20px;'>📖 GUIDE D'UTILISATION</h2>
                
                <h3 style='color: #2c3e50;'>Navigation</h3>
                <p>• Menu latéral : Naviguez entre les différents modules</p>
                <p>• Double-clic : Ouvre les détails d'un élément</p>
                <p>• Clic droit : Menu contextuel (si disponible)</p>
                
                <h3 style='color: #2c3e50; margin-top: 20px;'>Modules disponibles</h3>
                <p><b>📊 Tableau de bord</b> : Affiche les statistiques en temps réel</p>
                <p><b>📦 Produits</b> : Gestion complète du catalogue (CRUD)</p>
                <p><b>🏷️ Catégories</b> : Organisation des produits</p>
                <p><b>🚚 Fournisseurs</b> : Gestion des fournisseurs</p>
                <p><b>📈 Stock</b> : Suivi et ajustement des stocks</p>
                <p><b>🛒 Ventes</b> : Effectuer des ventes</p>
                <p><b>🧾 Factures</b> : Génération et gestion des factures</p>
                <p><b>📑 Rapports</b> : Statistiques et historiques</p>
                
                <h3 style='color: #2c3e50; margin-top: 20px;'>Raccourcis</h3>
                <p>• F1 : Aide</p>
                <p>• F5 : Actualiser</p>
                <p>• Ctrl+F : Rechercher</p>
                <p>• Ctrl+N : Nouveau (selon module)</p>
                
                <h3 style='color: #2c3e50; margin-top: 20px;'>Support</h3>
                <p>📧 Email: support@magasin.com</p>
                <p>📞 Tél: 01 23 45 67 89</p>
                <p>🕒 Horaires: 8h - 19h (Lun-Ven)</p>
            </div>
            </html>
            """;
        
        JOptionPane.showMessageDialog(this, helpMessage, "Aide", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "<html><div style='text-align: center; padding: 10px;'>" +
            "<h3 style='color: #f39c12;'>👋 Déconnexion</h3>" +
            "<p>Êtes-vous sûr de vouloir vous déconnecter ?</p>" +
            "</div></html>",
            "Déconnexion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            showNotification("Déconnexion en cours...", WARNING_COLOR);
            
            Timer timer = new Timer(800, e -> {
                clockTimer.stop();
                connexion loginForm = new connexion();
                loginForm.setVisible(true);
                dispose();
            });
            timer.setRepeats(false);
            timer.start();
        }
    }
    
    private void confirmExit() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "<html><div style='text-align: center; padding: 10px;'>" +
            "<h3 style='color: #e74c3c;'>❌ Quitter l'application</h3>" +
            "<p>Voulez-vous vraiment quitter l'application ?</p>" +
            "</div></html>",
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            clockTimer.stop();
            System.exit(0);
        }
    }
    
    private JButton createIconButton(final String icon, final String tooltip, final ActionListener listener) {
        final JButton button = new JButton(icon);
        button.setToolTipText(tooltip);
        button.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(255, 255, 255, 30));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(40, 40));
        button.addActionListener(listener);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(final MouseEvent e) {
                button.setBackground(new Color(255, 255, 255, 50));
            }
            
            @Override
            public void mouseExited(final MouseEvent e) {
                button.setBackground(new Color(255, 255, 255, 30));
            }
        });
        
        return button;
    }
    
    // Classe interne pour les éléments de menu
    private static class MenuItem {
        String icon;
        String text;
        String actionCommand;
        boolean isActive;
        
        MenuItem(String icon, String text, String actionCommand, boolean isActive) {
            this.icon = icon;
            this.text = text;
            this.actionCommand = actionCommand;
            this.isActive = isActive;
        }
    }
}