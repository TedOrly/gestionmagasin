package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.MenuDragMouseEvent;
import javax.swing.event.MouseInputAdapter;
import javax.swing.table.*;

public class UsersPanel extends JPanel {
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Color BORDER_COLOR = new Color(220, 220, 220);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private final admin parent;
    private final String currentRole;
    
    public UsersPanel(final admin parent, final String username, final String role) {
        this.parent = parent;
        this.currentRole = role;
        
        setLayout(new BorderLayout(0, 15));
        setBackground(new Color(245, 250, 255));
        
        if (role.equals("ADMIN") || role.equals("ADMINISTRATEUR")) {
            // En-tête avec boutons
            final JPanel header = createHeader();
            add(header, BorderLayout.NORTH);
            
            // Panneau de recherche
            final JPanel searchPanel = createSearchPanel();
            add(searchPanel, BorderLayout.NORTH);
            
            // Tableau des utilisateurs
            final JScrollPane scrollPane = createUsersTable();
            add(scrollPane, BorderLayout.CENTER);
        } else {
            final JPanel accessDeniedPanel = createAccessDeniedPanel();
            add(accessDeniedPanel, BorderLayout.CENTER);
        }
    }
    
    private JPanel createHeader() {
        final JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        
        final JLabel title = new JLabel("Gestion des utilisateurs");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        
        final JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        
        final JButton addBtn = createActionButton("➕", "Nouveau", PRIMARY_COLOR);
        final JButton editBtn = createActionButton("✏️", "Modifier", SECONDARY_COLOR);
        final JButton deleteBtn = createActionButton("🗑️", "Supprimer", DANGER_COLOR);
        final JButton resetBtn = createActionButton("🔑", "Réinitialiser", WARNING_COLOR);
        final JButton refreshBtn = createActionButton("🔄", "Actualiser", ACCENT_COLOR);
        
        addBtn.addActionListener(e -> showAddUserDialog());
        editBtn.addActionListener(e -> editUser());
        deleteBtn.addActionListener(e -> deleteUser());
        resetBtn.addActionListener(e -> resetPassword());
        refreshBtn.addActionListener(e -> refreshTable());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(refreshBtn);
        
        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createSearchPanel() {
        final JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setOpaque(false);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        final JButton searchBtn = createActionButton("🔍", "Rechercher", PRIMARY_COLOR);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchUsers());
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    private JScrollPane createUsersTable() {
        final String[] columns = {"ID", "Nom d'utilisateur", "Nom complet", "Email", "Rôle", "Statut", "Dernière connexion"};
        final Object[][] data = {
            {1, "admin", "Administrateur", "admin@magasin.com", "ADMIN", "✓ Actif", "15/02/2025 08:30"},
            {2, "jean.dupont", "Jean Dupont", "jean.dupont@magasin.com", "GERANT", "✓ Actif", "15/02/2025 09:15"},
            {3, "marie.martin", "Marie Martin", "marie.martin@magasin.com", "CAISSIER", "✓ Actif", "15/02/2025 10:00"},
            {4, "pierre.durand", "Pierre Durand", "pierre.durand@magasin.com", "CAISSIER", "✗ Inactif", "10/02/2025 14:30"},
            {5, "sophie.bernard", "Sophie Bernard", "sophie.bernard@magasin.com", "GERANT", "✓ Actif", "15/02/2025 11:20"},
        };
        
        tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(final int row, final int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        final JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 38));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        final JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private JPanel createAccessDeniedPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        
        final JLabel iconLabel = new JLabel("⛔");
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 64));
        iconLabel.setForeground(DANGER_COLOR);
        
        final JLabel messageLabel = new JLabel("Accès non autorisé - Droits d'administration requis");
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        messageLabel.setForeground(DANGER_COLOR);
        
        final JLabel infoLabel = new JLabel("Votre rôle actuel: " + currentRole);
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLabel.setForeground(TEXT_COLOR);
        
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        panel.add(iconLabel, gbc);
        panel.add(messageLabel, gbc);
        panel.add(infoLabel, gbc);
        
        return panel;
    }
    
    private void showAddUserDialog() {
        final JDialog dialog = new JDialog(parent, "Ajouter un utilisateur", true);
        dialog.setSize(450, 450);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        final JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        final GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        final String[] labels = {"Nom d'utilisateur:", "Nom complet:", "Email:", "Mot de passe:", "Confirmer mot de passe:"};
        final JTextField[] fields = new JTextField[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            final JPanel row = new JPanel(new BorderLayout(5, 0));
            row.setOpaque(false);
            
            final JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Segoe UI", Font.BOLD, 12));
            label.setPreferredSize(new Dimension(150, 25));
            
            if (i < 3) {
                fields[i] = new JTextField();
            } else {
                fields[i] = new JPasswordField();
            }
            fields[i].setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            row.add(label, BorderLayout.WEST);
            row.add(fields[i], BorderLayout.CENTER);
            
            formPanel.add(row, gbc);
        }
        
        // Rôle
        final JPanel roleRow = new JPanel(new BorderLayout(5, 0));
        roleRow.setOpaque(false);
        final JLabel roleLabel = new JLabel("Rôle:");
        roleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        roleLabel.setPreferredSize(new Dimension(150, 25));
        
        final JComboBox<String> roleCombo = new JComboBox<>(new String[]{"ADMIN", "GERANT", "CAISSIER"});
        roleCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        roleRow.add(roleLabel, BorderLayout.WEST);
        roleRow.add(roleCombo, BorderLayout.CENTER);
        formPanel.add(roleRow, gbc);
        
        final JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        final JButton saveBtn = new JButton("Créer l'utilisateur");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        final JButton cancelBtn = new JButton("Annuler");
        cancelBtn.setBackground(Color.GRAY);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        saveBtn.addActionListener(e -> {
            if (!fields[0].getText().trim().isEmpty() && 
                !fields[1].getText().trim().isEmpty() &&
                !fields[3].getText().isEmpty()) {
                
                if (fields[3].getText().equals(fields[4].getText())) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Utilisateur créé avec succès!", 
                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    parent.showNotification("Nouvel utilisateur créé", ACCENT_COLOR);
                } else {
                    JOptionPane.showMessageDialog(dialog, 
                        "Les mots de passe ne correspondent pas", 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(dialog, 
                    "Veuillez remplir tous les champs obligatoires", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editUser() {
        final int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            final String username = (String) table.getValueAt(selectedRow, 1);
            JOptionPane.showMessageDialog(parent, 
                "Modification de l'utilisateur: " + username, 
                "Modifier un utilisateur", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Module de modification en cours de développement", PRIMARY_COLOR);
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner un utilisateur à modifier", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void deleteUser() {
        final int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            final String username = (String) table.getValueAt(selectedRow, 1);
            final String fullName = (String) table.getValueAt(selectedRow, 2);
            
            if (username.equals("admin")) {
                JOptionPane.showMessageDialog(parent, 
                    "Impossible de supprimer le compte administrateur principal", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            final int confirm = JOptionPane.showConfirmDialog(parent, 
                "Êtes-vous sûr de vouloir supprimer l'utilisateur : " + fullName + " ?", 
                "Confirmation de suppression", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.removeRow(selectedRow);
                parent.showNotification("Utilisateur supprimé avec succès", DANGER_COLOR);
            }
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner un utilisateur à supprimer", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void resetPassword() {
        final int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            final String username = (String) table.getValueAt(selectedRow, 1);
            
            final int confirm = JOptionPane.showConfirmDialog(parent, 
                "Réinitialiser le mot de passe de l'utilisateur : " + username + " ?\n" +
                "Le nouveau mot de passe sera généré automatiquement.", 
                "Réinitialisation mot de passe", JOptionPane.YES_NO_OPTION);
                
            if (confirm == JOptionPane.YES_OPTION) {
                final String newPassword = generateRandomPassword();
                JOptionPane.showMessageDialog(parent, 
                    "Nouveau mot de passe pour " + username + ": " + newPassword + 
                    "\n\nVeuillez noter ce mot de passe et le communiquer à l'utilisateur.", 
                    "Mot de passe réinitialisé", JOptionPane.INFORMATION_MESSAGE);
                parent.showNotification("Mot de passe réinitialisé", WARNING_COLOR);
            }
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner un utilisateur", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private String generateRandomPassword() {
        final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            final int index = (int)(Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }
    
    private void searchUsers() {
        final String searchTerm = searchField.getText().trim().toLowerCase();
        if (!searchTerm.isEmpty()) {
            final List<Integer> matchingRows = new ArrayList<>();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                final String username = tableModel.getValueAt(i, 1).toString().toLowerCase();
                final String fullName = tableModel.getValueAt(i, 2).toString().toLowerCase();
                final String email = tableModel.getValueAt(i, 3).toString().toLowerCase();
                
                if (username.contains(searchTerm) || fullName.contains(searchTerm) || email.contains(searchTerm)) {
                    matchingRows.add(i);
                }
            }
            
            if (matchingRows.isEmpty()) {
                JOptionPane.showMessageDialog(parent, 
                    "Aucun utilisateur trouvé pour: " + searchTerm, 
                    "Résultat de recherche", JOptionPane.INFORMATION_MESSAGE);
            } else {
                final StringBuilder result = new StringBuilder("Utilisateurs trouvés:\n");
                for (final int row : matchingRows) {
                    result.append("- ").append(tableModel.getValueAt(row, 2))
                          .append(" (").append(tableModel.getValueAt(row, 1)).append(")\n");
                }
                JOptionPane.showMessageDialog(parent, result.toString(), 
                    "Résultat de recherche", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        parent.showNotification("Données actualisées", SECONDARY_COLOR);
    }
    
    private JButton createActionButton(final String icon, final String text, final Color bgColor) {
        final JButton button = new JButton(icon + " " + text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 35));
        
        button.addMouseListener(new MouseInputAdapter() {
            public <MouseEvent> void mouseEntered(final MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            public void mouseExited(final MenuDragMouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}