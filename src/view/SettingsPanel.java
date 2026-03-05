package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class SettingsPanel extends JPanel {
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    
    private final admin parent;
    private Color WARNING_COLOR;
    
    public SettingsPanel(final admin parent, final String username, final String role) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 250, 255));
        
        final JLabel title = new JLabel("⚙️ Paramètres", SwingConstants.CENTER);
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);
        
        final JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        tabbedPane.addTab("Général", createGeneralPanel());
        tabbedPane.addTab("Magasin", createStorePanel());
        tabbedPane.addTab("Facturation", createInvoicePanel());
        tabbedPane.addTab("Stock", createStockPanel());
        tabbedPane.addTab("Sauvegarde", createBackupPanel());
        tabbedPane.addTab("Utilisateurs", createUserPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createGeneralPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(panel, gbc, "Langue:", new JComboBox<>(new String[]{"Français", "Anglais"}));
        addSettingRow(panel, gbc, "Thème:", new JComboBox<>(new String[]{"Clair", "Sombre", "Système"}));
        addSettingRow(panel, gbc, "Devise:", new JComboBox<>(new String[]{"FCFA", "Euro", "Dollar"}));
        addSettingRow(panel, gbc, "Format date:", new JComboBox<>(new String[]{"dd/MM/yyyy", "MM/dd/yyyy", "yyyy-MM-dd"}));
        addSettingRow(panel, gbc, "Notifications:", createCheckBox("Activer les notifications"));
        
        final JButton saveBtn = new JButton("Enregistrer");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Paramètres enregistrés", "Succès", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Paramètres mis à jour", ACCENT_COLOR);
        });
        
        final JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(btnPanel, gbc);
        
        return panel;
    }
    
    private JPanel createStorePanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(panel, gbc, "Nom du magasin:", new JTextField("Mon Magasin"));
        addSettingRow(panel, gbc, "Adresse:", new JTextField("123 Rue du Commerce"));
        addSettingRow(panel, gbc, "Téléphone:", new JTextField("01 23 45 67 89"));
        addSettingRow(panel, gbc, "Email:", new JTextField("contact@magasin.com"));
        addSettingRow(panel, gbc, "N° TVA:", new JTextField("FR12345678901"));
        addSettingRow(panel, gbc, "Site web:", new JTextField("www.monmagasin.com"));
        
        final JButton saveBtn = new JButton("Enregistrer");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Informations du magasin mises à jour", "Succès", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Informations mises à jour", ACCENT_COLOR);
        });
        
        final JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(btnPanel, gbc);
        
        return panel;
    }
    
    private JPanel createInvoicePanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(panel, gbc, "Préfixe facture:", new JTextField("INV"));
        addSettingRow(panel, gbc, "Prochain numéro:", new JTextField("1001"));
        addSettingRow(panel, gbc, "Format numéro:", new JComboBox<>(new String[]{"INV-YYYYMM-XXXXX", "F-YYYY-XXXXX", "INV-XXXXX"}));
        addSettingRow(panel, gbc, "TVA par défaut (%):", new JTextField("20"));
        addSettingRow(panel, gbc, "Délai paiement (jours):", new JTextField("30"));
        addSettingRow(panel, gbc, "Générer PDF auto:", createCheckBox("Oui"));
        
        final JButton saveBtn = new JButton("Enregistrer");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Paramètres de facturation enregistrés", "Succès", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Paramètres mis à jour", ACCENT_COLOR);
        });
        
        final JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(btnPanel, gbc);
        
        return panel;
    }
    
    private JPanel createStockPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(panel, gbc, "Seuil alerte stock:", new JTextField("10"));
        addSettingRow(panel, gbc, "Stock minimum par défaut:", new JTextField("5"));
        addSettingRow(panel, gbc, "Stock maximum par défaut:", new JTextField("100"));
        addSettingRow(panel, gbc, "Emplacement par défaut:", new JTextField("A-01"));
        addSettingRow(panel, gbc, "Alertes email:", createCheckBox("Oui"));
        addSettingRow(panel, gbc, "Mouvements obligatoires:", createCheckBox("Oui"));
        
        final JButton saveBtn = new JButton("Enregistrer");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Paramètres de stock enregistrés", "Succès", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Paramètres mis à jour", ACCENT_COLOR);
        });
        
        final JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(btnPanel, gbc);
        
        return panel;
    }
    
    private JPanel createBackupPanel() {
        final JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        final JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(infoPanel, gbc, "Dossier sauvegarde:", new JTextField("./backups"));
        addSettingRow(infoPanel, gbc, "Sauvegarde auto:", new JComboBox<>(new String[]{"Désactivée", "Tous les jours", "Toutes les semaines", "Tous les mois"}));
        addSettingRow(infoPanel, gbc, "Heure sauvegarde:", new JTextField("23:00"));
        addSettingRow(infoPanel, gbc, "Conserver (jours):", new JTextField("30"));
        
        final JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        final JButton backupBtn = new JButton("💾 Sauvegarder maintenant");
        backupBtn.setBackground(PRIMARY_COLOR);
        backupBtn.setForeground(Color.WHITE);
        backupBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backupBtn.setBorderPainted(false);
        backupBtn.setFocusPainted(false);
        backupBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backupBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Sauvegarde en cours...\nFichier: backup_" + System.currentTimeMillis() + ".sql", 
                "Sauvegarde", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Sauvegarde terminée", ACCENT_COLOR);
        });
        
        final JButton restoreBtn = new JButton("🔄 Restaurer");
        restoreBtn.setBackground(SECONDARY_COLOR);
        restoreBtn.setForeground(Color.WHITE);
        restoreBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        restoreBtn.setBorderPainted(false);
        restoreBtn.setFocusPainted(false);
        restoreBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        restoreBtn.addActionListener(e -> {
            final JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(panel) == JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(panel, "Restauration à partir de: " + fileChooser.getSelectedFile().getName(), 
                    "Restauration", JOptionPane.INFORMATION_MESSAGE);
                parent.showNotification("Restauration terminée", WARNING_COLOR);
            }
        });
        
        buttonPanel.add(backupBtn);
        buttonPanel.add(restoreBtn);
        
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createUserPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        addSettingRow(panel, gbc, "Tentatives max connexion:", new JTextField("3"));
        addSettingRow(panel, gbc, "Verrouillage (minutes):", new JTextField("30"));
        addSettingRow(panel, gbc, "Expiration mot de passe (jours):", new JTextField("90"));
        addSettingRow(panel, gbc, "Complexité mot de passe:", new JComboBox<>(new String[]{"Faible", "Moyenne", "Élevée"}));
        addSettingRow(panel, gbc, "Journalisation actions:", createCheckBox("Oui"));
        
        final JButton saveBtn = new JButton("Enregistrer");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Paramètres utilisateurs enregistrés", "Succès", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Paramètres mis à jour", ACCENT_COLOR);
        });
        
        final JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(saveBtn);
        
        gbc.insets = new Insets(20, 5, 5, 5);
        panel.add(btnPanel, gbc);
        
        return panel;
    }
    
    private void addSettingRow(final JPanel panel, final GridBagConstraints gbc, final String label, final JComponent component) {
        final JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        
        final JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        jLabel.setPreferredSize(new Dimension(200, 25));
        
        row.add(jLabel, BorderLayout.WEST);
        row.add(component, BorderLayout.CENTER);
        
        panel.add(row, gbc);
    }
    
    private JCheckBox createCheckBox(final String text) {
        final JCheckBox checkBox = new JCheckBox(text);
        checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        checkBox.setOpaque(false);
        return checkBox;
    }
}