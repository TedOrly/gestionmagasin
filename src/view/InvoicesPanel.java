package view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;

public class InvoicesPanel extends JPanel {
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Color BORDER_COLOR = new Color(220, 220, 220);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);

    public static Color getDANGER_COLOR() {
        return DANGER_COLOR;
    }
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> typeFilter;
    private JComboBox<String> statusFilter;
    private final admin parent;
    
    public InvoicesPanel(admin parent, String username, String role) {
        this.parent = parent;
        setLayout(new BorderLayout(0, 15));
        setBackground(new Color(245, 250, 255));
        
        // En-tête avec boutons
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des factures
        JScrollPane scrollPane = createInvoicesTable();
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        
        JLabel title = new JLabel("Gestion des factures");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        
        JButton newBtn = createActionButton("➕", "Nouvelle facture", ACCENT_COLOR);
        JButton pdfBtn = createActionButton("📄", "Générer PDF", PRIMARY_COLOR);
        JButton printBtn = createActionButton("🖨️", "Imprimer", SECONDARY_COLOR);
        JButton historyBtn = createActionButton("📜", "Historique", WARNING_COLOR);
        JButton refreshBtn = createActionButton("🔄", "Actualiser", SECONDARY_COLOR);
        
        newBtn.addActionListener(e -> createNewInvoice());
        pdfBtn.addActionListener(e -> generatePDF());
        printBtn.addActionListener(e -> printInvoice());
        historyBtn.addActionListener(e -> showHistory());
        refreshBtn.addActionListener(e -> refreshTable());
        
        buttonPanel.add(newBtn);
        buttonPanel.add(pdfBtn);
        buttonPanel.add(printBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(refreshBtn);
        
        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setOpaque(false);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);
        
        filterPanel.add(new JLabel("Type:"));
        typeFilter = new JComboBox<>(new String[]{"Tous", "Vente", "Achat"});
        typeFilter.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        typeFilter.setPreferredSize(new Dimension(100, 38));
        
        filterPanel.add(new JLabel("Statut:"));
        statusFilter = new JComboBox<>(new String[]{"Tous", "Émise", "Payée", "En retard", "Annulée"});
        statusFilter.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusFilter.setPreferredSize(new Dimension(100, 38));
        
        JButton filterBtn = createActionButton("🔍", "Filtrer", PRIMARY_COLOR);
        filterBtn.setPreferredSize(new Dimension(100, 38));
        filterBtn.addActionListener(e -> filterInvoices());
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        JButton searchBtn = createActionButton("🔍", "Rechercher", PRIMARY_COLOR);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchInvoices());
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.add(filterPanel, BorderLayout.WEST);
        leftPanel.add(filterBtn, BorderLayout.EAST);
        
        searchPanel.add(leftPanel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    private JScrollPane createInvoicesTable() {
        String[] columns = {"N° Facture", "Date", "Type", "Client/Fournisseur", "Montant HT", "TVA", "Montant TTC", "Statut"};
        Object[][] data = {
            {"INV-202502-000001", "15/02/2025", "Vente", "Client: Dupont Jean", "450 000", "90 000", "540 000", "Payée"},
            {"INV-202502-000002", "14/02/2025", "Vente", "Client: Martin Sophie", "230 000", "46 000", "276 000", "Payée"},
            {"INV-202502-000003", "13/02/2025", "Achat", "Fourn: Tech Distribution", "780 000", "156 000", "936 000", "Émise"},
            {"INV-202502-000004", "12/02/2025", "Vente", "Client: Bernard Pierre", "125 000", "25 000", "150 000", "En retard"},
            {"INV-202502-000005", "11/02/2025", "Vente", "Client: Petit Lucas", "89 000", "17 800", "106 800", "Payée"},
            {"INV-202502-000006", "10/02/2025", "Achat", "Fourn: Mobilier Pro", "450 000", "90 000", "540 000", "Annulée"},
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
                switch (status) {
                    case "Payée" -> comp.setBackground(new Color(230, 255, 230));
                    case "En retard" -> comp.setBackground(new Color(255, 230, 230));
                    case "Annulée" -> comp.setBackground(Color.LIGHT_GRAY);
                    default -> comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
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
    
    private void createNewInvoice() {
        JDialog dialog = new JDialog(parent, "Nouvelle facture", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Numéro facture automatique
        JPanel numRow = new JPanel(new BorderLayout(5, 0));
        numRow.setOpaque(false);
        JLabel numLabel = new JLabel("N° Facture:");
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        numLabel.setPreferredSize(new Dimension(120, 25));
        
        String invoiceNum = "INV-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMM")) + "-" + 
                           String.format("%06d", (int)(Math.random() * 1000000));
        JTextField numField = new JTextField(invoiceNum);
        numField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        numField.setEditable(false);
        
        numRow.add(numLabel, BorderLayout.WEST);
        numRow.add(numField, BorderLayout.CENTER);
        formPanel.add(numRow, gbc);
        
        // Type
        JPanel typeRow = new JPanel(new BorderLayout(5, 0));
        typeRow.setOpaque(false);
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        typeLabel.setPreferredSize(new Dimension(120, 25));
        
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Vente", "Achat"});
        typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        typeRow.add(typeLabel, BorderLayout.WEST);
        typeRow.add(typeCombo, BorderLayout.CENTER);
        formPanel.add(typeRow, gbc);
        
        // Client/Fournisseur
        JPanel clientRow = new JPanel(new BorderLayout(5, 0));
        clientRow.setOpaque(false);
        JLabel clientLabel = new JLabel("Client/Fournisseur:");
        clientLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        clientLabel.setPreferredSize(new Dimension(120, 25));
        
        JComboBox<String> clientCombo = new JComboBox<>(new String[]{
            "Dupont Jean", "Martin Sophie", "Bernard Pierre", "Tech Distribution", "Mobilier Pro"
        });
        clientCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        clientRow.add(clientLabel, BorderLayout.WEST);
        clientRow.add(clientCombo, BorderLayout.CENTER);
        formPanel.add(clientRow, gbc);
        
        // Montant
        JPanel amountRow = new JPanel(new BorderLayout(5, 0));
        amountRow.setOpaque(false);
        JLabel amountLabel = new JLabel("Montant HT:");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        amountLabel.setPreferredSize(new Dimension(120, 25));
        
        JTextField amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        amountRow.add(amountLabel, BorderLayout.WEST);
        amountRow.add(amountField, BorderLayout.CENTER);
        formPanel.add(amountRow, gbc);
        
        // Date échéance
        JPanel dueRow = new JPanel(new BorderLayout(5, 0));
        dueRow.setOpaque(false);
        JLabel dueLabel = new JLabel("Date échéance:");
        dueLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        dueLabel.setPreferredSize(new Dimension(120, 25));
        
        JTextField dueField = new JTextField(LocalDateTime.now().plusDays(30).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        dueField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        dueRow.add(dueLabel, BorderLayout.WEST);
        dueRow.add(dueField, BorderLayout.CENTER);
        formPanel.add(dueRow, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton saveBtn = new JButton("Générer la facture");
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
            JOptionPane.showMessageDialog(dialog, 
                "Facture générée avec succès!\nNuméro: " + invoiceNum, 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            parent.showNotification("Nouvelle facture créée", ACCENT_COLOR);
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void generatePDF() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String invoiceNum = (String) table.getValueAt(selectedRow, 0);
            JOptionPane.showMessageDialog(parent, 
                "PDF généré pour la facture: " + invoiceNum + "\nEmplacement: ./factures/" + invoiceNum + ".pdf", 
                "Génération PDF", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("PDF généré avec succès", PRIMARY_COLOR);
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner une facture", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void printInvoice() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String invoiceNum = (String) table.getValueAt(selectedRow, 0);
            JOptionPane.showMessageDialog(parent, 
                "Impression de la facture: " + invoiceNum, 
                "Impression", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Document envoyé à l'imprimante", PRIMARY_COLOR);
        } else {
            JOptionPane.showMessageDialog(parent, 
                "Veuillez sélectionner une facture", 
                "Attention", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void showHistory() {
        JDialog dialog = new JDialog(parent, "Historique des factures", true);
        dialog.setSize(800, 500);
        dialog.setLocationRelativeTo(parent);
        
        String[] columns = {"Mois", "Nombre factures", "Montant total", "Moyenne", "Payées", "Impayées"};
        Object[][] data = {
            {"Janvier 2025", 45, "4 850 000 FCFA", "107 778 FCFA", 38, 7},
            {"Février 2025", 32, "3 210 000 FCFA", "100 313 FCFA", 28, 4},
            {"Décembre 2024", 52, "5 670 000 FCFA", "109 038 FCFA", 45, 7},
            {"Novembre 2024", 48, "5 120 000 FCFA", "106 667 FCFA", 42, 6},
        };
        
        JTable historyTable = new JTable(data, columns);
        historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        historyTable.setRowHeight(30);
        
        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Graphique simple
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Statistiques"));
        statsPanel.add(createStatBox("Total factures", "177", PRIMARY_COLOR));
        statsPanel.add(createStatBox("Montant total", "18 850 000 FCFA", ACCENT_COLOR));
        statsPanel.add(createStatBox("Taux recouvrement", "86%", WARNING_COLOR));
        
        dialog.add(statsPanel, BorderLayout.NORTH);
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.setVisible(true);
    }
    
    private JPanel createStatBox(String label, String value, Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBorder(BorderFactory.createLineBorder(color));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        panel.add(valueLabel);
        panel.add(labelLabel);
        
        return panel;
    }
    
    private void filterInvoices() {
        String type = (String) typeFilter.getSelectedItem();
        String status = (String) statusFilter.getSelectedItem();
        
        JOptionPane.showMessageDialog(parent, 
            "Filtrage appliqué:\nType: " + type + "\nStatut: " + status, 
            "Filtrage", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchInvoices() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        if (!searchTerm.isEmpty()) {
            List<Integer> matchingRows = new ArrayList<>();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String invoiceNum = tableModel.getValueAt(i, 0).toString().toLowerCase();
                String client = tableModel.getValueAt(i, 3).toString().toLowerCase();
                if (invoiceNum.contains(searchTerm) || client.contains(searchTerm)) {
                    matchingRows.add(i);
                }
            }
            
            if (matchingRows.isEmpty()) {
                JOptionPane.showMessageDialog(parent, 
                    "Aucune facture trouvée pour: " + searchTerm, 
                    "Résultat de recherche", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder result = new StringBuilder("Factures trouvées:\n");
                for (int row : matchingRows) {
                    result.append("- ").append(tableModel.getValueAt(row, 0))
                          .append(" (").append(tableModel.getValueAt(row, 3)).append(")\n");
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
            @SuppressWarnings("override")
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @SuppressWarnings("override")
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}