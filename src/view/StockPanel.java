package view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;

public class StockPanel extends JPanel {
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
    
    public StockPanel(admin parent, String username, String role) {
        this.parent = parent;
        setLayout(new BorderLayout(0, 15));
        setBackground(new Color(245, 250, 255));
        
        // En-tête avec boutons
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des stocks
        JScrollPane scrollPane = createStockTable();
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        
        JLabel title = new JLabel("Gestion des stocks");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        
        JButton entryBtn = createActionButton("📥", "Entrée", ACCENT_COLOR);
        JButton exitBtn = createActionButton("📤", "Sortie", WARNING_COLOR);
        JButton adjustBtn = createActionButton("⚖️", "Ajustement", PRIMARY_COLOR);
        JButton alertBtn = createActionButton("⚠️", "Alertes", DANGER_COLOR);
        JButton refreshBtn = createActionButton("🔄", "Actualiser", SECONDARY_COLOR);
        
        entryBtn.addActionListener(e -> showStockEntryDialog());
        exitBtn.addActionListener(e -> showStockExitDialog());
        adjustBtn.addActionListener(e -> showStockAdjustDialog());
        alertBtn.addActionListener(e -> showStockAlerts());
        refreshBtn.addActionListener(e -> refreshTable());
        
        buttonPanel.add(entryBtn);
        buttonPanel.add(exitBtn);
        buttonPanel.add(adjustBtn);
        buttonPanel.add(alertBtn);
        buttonPanel.add(refreshBtn);
        
        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setOpaque(false);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        filterPanel.setOpaque(false);
        
        String[] filters = {"Tous les produits", "Stock faible", "Rupture de stock"};
        JComboBox<String> filterCombo = new JComboBox<>(filters);
        filterCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        filterCombo.setPreferredSize(new Dimension(150, 38));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        JButton searchBtn = createActionButton("🔍", "Rechercher", PRIMARY_COLOR);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchProducts());
        
        filterPanel.add(new JLabel("Filtre:"));
        filterPanel.add(filterCombo);
        
        searchPanel.add(filterPanel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    private JScrollPane createStockTable() {
        String[] columns = {"ID", "Code", "Produit", "Catégorie", "Stock actuel", "Stock min", "Emplacement", "Statut"};
        Object[][] data = {
            {1, "PR001", "Ordinateur Portable HP", "Électronique", 12, 5, "A-12", "✓ Normal"},
            {2, "PR002", "Souris Sans Fil", "Électronique", 45, 10, "B-03", "✓ Normal"},
            {3, "PR003", "Clavier Mécanique", "Électronique", 8, 10, "B-04", "⚠ Stock faible"},
            {4, "PR004", "Écran 24\"", "Électronique", 5, 10, "A-15", "⚠ Stock faible"},
            {5, "PR005", "Disque Dur 1To", "Électronique", 23, 15, "C-07", "✓ Normal"},
            {6, "PR006", "Chaise Bureau", "Mobilier", 2, 5, "D-01", "⚠ Stock faible"},
            {7, "PR007", "Table Bureau", "Mobilier", 0, 3, "D-02", "✗ Rupture"},
            {8, "PR008", "Lampe LED", "Éclairage", 67, 20, "E-09", "✓ Normal"},
        };
        
        tableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                
                String status = (String) getValueAt(row, 7);
                if (status.contains("⚠")) {
                    comp.setBackground(new Color(255, 243, 205));
                } else if (status.contains("✗")) {
                    comp.setBackground(new Color(255, 235, 235));
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                }
                
                return comp;
            }
        };
        
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 38));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private void showStockEntryDialog() {
        JDialog dialog = new JDialog(parent, "Entrée en stock", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Sélection du produit
        JPanel productRow = new JPanel(new BorderLayout(5, 0));
        productRow.setOpaque(false);
        JLabel productLabel = new JLabel("Produit:");
        productLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        productLabel.setPreferredSize(new Dimension(120, 25));
        
        JComboBox<String> productCombo = new JComboBox<>(new String[]{
            "Ordinateur Portable HP", "Souris Sans Fil", "Clavier Mécanique", 
            "Écran 24\"", "Disque Dur 1To", "Chaise Bureau"
        });
        productCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        productRow.add(productLabel, BorderLayout.WEST);
        productRow.add(productCombo, BorderLayout.CENTER);
        formPanel.add(productRow, gbc);
        
        // Quantité
        JPanel qtyRow = new JPanel(new BorderLayout(5, 0));
        qtyRow.setOpaque(false);
        JLabel qtyLabel = new JLabel("Quantité:");
        qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        qtyLabel.setPreferredSize(new Dimension(120, 25));
        
        JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        qtySpinner.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        qtyRow.add(qtyLabel, BorderLayout.WEST);
        qtyRow.add(qtySpinner, BorderLayout.CENTER);
        formPanel.add(qtyRow, gbc);
        
        // Prix unitaire
        JPanel priceRow = new JPanel(new BorderLayout(5, 0));
        priceRow.setOpaque(false);
        JLabel priceLabel = new JLabel("Prix unitaire:");
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        priceLabel.setPreferredSize(new Dimension(120, 25));
        
        JTextField priceField = new JTextField();
        priceField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        priceRow.add(priceLabel, BorderLayout.WEST);
        priceRow.add(priceField, BorderLayout.CENTER);
        formPanel.add(priceRow, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton saveBtn = new JButton("Valider l'entrée");
        saveBtn.setBackground(ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton cancelBtn = new JButton("Annuler");
        cancelBtn.setBackground(Color.GRAY);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        saveBtn.addActionListener(e -> {
            int qty = (int) qtySpinner.getValue();
            JOptionPane.showMessageDialog(dialog, 
                "Entrée en stock validée : " + qty + " unité(s) ajoutée(s)\nProduit: " + productCombo.getSelectedItem(), 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            parent.showNotification("Stock mis à jour avec succès", ACCENT_COLOR);
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void showStockExitDialog() {
        JDialog dialog = new JDialog(parent, "Sortie de stock", true);
        dialog.setSize(450, 350);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Sélection du produit
        JPanel productRow = new JPanel(new BorderLayout(5, 0));
        productRow.setOpaque(false);
        JLabel productLabel = new JLabel("Produit:");
        productLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        productLabel.setPreferredSize(new Dimension(120, 25));
        
        JComboBox<String> productCombo = new JComboBox<>(new String[]{
            "Ordinateur Portable HP", "Souris Sans Fil", "Clavier Mécanique"
        });
        productCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        productRow.add(productLabel, BorderLayout.WEST);
        productRow.add(productCombo, BorderLayout.CENTER);
        formPanel.add(productRow, gbc);
        
        // Quantité
        JPanel qtyRow = new JPanel(new BorderLayout(5, 0));
        qtyRow.setOpaque(false);
        JLabel qtyLabel = new JLabel("Quantité:");
        qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        qtyLabel.setPreferredSize(new Dimension(120, 25));
        
        JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        qtySpinner.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        qtyRow.add(qtyLabel, BorderLayout.WEST);
        qtyRow.add(qtySpinner, BorderLayout.CENTER);
        formPanel.add(qtyRow, gbc);
        
        // Motif
        JPanel motifRow = new JPanel(new BorderLayout(5, 0));
        motifRow.setOpaque(false);
        JLabel motifLabel = new JLabel("Motif:");
        motifLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        motifLabel.setPreferredSize(new Dimension(120, 25));
        
        JComboBox<String> motifCombo = new JComboBox<>(new String[]{
            "Vente", "Retour fournisseur", "Perte", "Casse"
        });
        motifCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        motifRow.add(motifLabel, BorderLayout.WEST);
        motifRow.add(motifCombo, BorderLayout.CENTER);
        formPanel.add(motifRow, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton saveBtn = new JButton("Valider la sortie");
        saveBtn.setBackground(WARNING_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveBtn.setBorderPainted(false);
        saveBtn.setFocusPainted(false);
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton cancelBtn = new JButton("Annuler");
        cancelBtn.setBackground(Color.GRAY);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        saveBtn.addActionListener(e -> {
            int qty = (int) qtySpinner.getValue();
            JOptionPane.showMessageDialog(dialog, 
                "Sortie de stock validée : " + qty + " unité(s) retirée(s)\nMotif: " + motifCombo.getSelectedItem(), 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            parent.showNotification("Stock mis à jour avec succès", WARNING_COLOR);
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void showStockAdjustDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String productName = (String) table.getValueAt(selectedRow, 2);
            int currentStock = (int) table.getValueAt(selectedRow, 4);
            
            String input = JOptionPane.showInputDialog(parent,
                "Produit: " + productName + "\nStock actuel: " + currentStock +
                "\n\nNouvelle quantité:", 
                "Ajustement manuel du stock", JOptionPane.QUESTION_MESSAGE);
            
            if (input != null) {
                try {
                    int newStock = Integer.parseInt(input);
                    int diff = newStock - currentStock;
                    
                    int confirm = JOptionPane.showConfirmDialog(parent,
                        "Confirmer l'ajustement?\n" +
                        "Stock actuel: " + currentStock + "\n" +
                        "Nouveau stock: " + newStock + "\n" +
                        "Différence: " + (diff > 0 ? "+" : "") + diff,
                        "Confirmation", JOptionPane.YES_NO_OPTION);
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        table.setValueAt(newStock, selectedRow, 4);
                        parent.showNotification("Stock ajusté avec succès", PRIMARY_COLOR);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(parent, 
                        "Veuillez entrer un nombre valide", 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner un produit à ajuster", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void showStockAlerts() {
        StringBuilder alertMessage = new StringBuilder();
        alertMessage.append("📋 ALERTES STOCK\n\n");
        alertMessage.append("Produits avec stock faible ou rupture:\n\n");
        
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String status = (String) table.getValueAt(i, 7);
            if (status.contains("⚠") || status.contains("✗")) {
                alertMessage.append("• ").append(table.getValueAt(i, 2))
                    .append(": ").append(table.getValueAt(i, 4))
                    .append(" (min: ").append(table.getValueAt(i, 5))
                    .append(") - ").append(status).append("\n");
            }
        }
        
        JOptionPane.showMessageDialog(parent, alertMessage.toString(), 
            "Alertes stock", JOptionPane.WARNING_MESSAGE);
    }
    
    private void searchProducts() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        if (!searchTerm.isEmpty()) {
            List<Integer> matchingRows = new ArrayList<>();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String code = tableModel.getValueAt(i, 1).toString().toLowerCase();
                String name = tableModel.getValueAt(i, 2).toString().toLowerCase();
                if (code.contains(searchTerm) || name.contains(searchTerm)) {
                    matchingRows.add(i);
                }
            }
            
            if (matchingRows.isEmpty()) {
                JOptionPane.showMessageDialog(parent, 
                    "Aucun produit trouvé pour: " + searchTerm, 
                    "Résultat de recherche", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder result = new StringBuilder("Produits trouvés:\n");
                for (int row : matchingRows) {
                    result.append("• ").append(tableModel.getValueAt(row, 2))
                          .append(" (Stock: ").append(tableModel.getValueAt(row, 4))
                          .append(")\n");
                }
                JOptionPane.showMessageDialog(parent, result.toString(), 
                    "Résultat de recherche", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void refreshTable() {
        parent.showNotification("Données actualisées", SECONDARY_COLOR);
    }
    
    private JButton createActionButton(String icon, String text, Color bgColor) {
        JButton button = new JButton(icon + " " + text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 35));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}