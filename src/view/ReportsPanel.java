package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.MouseInputAdapter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class ReportsPanel extends JPanel {
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Color BORDER_COLOR = new Color(220, 220, 220);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    
    private JTable salesTable;
    private DefaultTableModel salesTableModel;
    private JTextField startDateField;
    private JTextField endDateField;
    private JLabel totalSalesLabel;
    private JLabel avgSalesLabel;
    private JLabel nbSalesLabel;
    private final admin parent;
    
    public ReportsPanel(final admin parent, final String username, final String role) {
        this.parent = parent;
        setLayout(new BorderLayout(0, 15));
        setBackground(new Color(245, 250, 255));
        
        // En-tête
        final JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de filtres
        final JPanel filterPanel = createFilterPanel();
        add(filterPanel, BorderLayout.NORTH);
        
        // Panneau des statistiques
        final JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.NORTH);
        
        // Tableau des ventes
        final JScrollPane scrollPane = createSalesTable();
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JPanel createHeader() {
        final JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        
        final JLabel title = new JLabel("Rapports et statistiques");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        
        final JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        
        final JButton exportBtn = createActionButton("📊", "Exporter", PRIMARY_COLOR);
        final JButton printBtn = createActionButton("🖨️", "Imprimer", SECONDARY_COLOR);
        final JButton refreshBtn = createActionButton("🔄", "Actualiser", ACCENT_COLOR);
        
        exportBtn.addActionListener(e -> exportReport());
        printBtn.addActionListener(e -> printReport());
        refreshBtn.addActionListener(e -> refreshData());
        
        buttonPanel.add(exportBtn);
        buttonPanel.add(printBtn);
        buttonPanel.add(refreshBtn);
        
        header.add(title, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createFilterPanel() {
        final JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        filterPanel.setOpaque(false);
        filterPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        filterPanel.add(new JLabel("Du:"));
        startDateField = new JTextField(LocalDate.now().minusDays(30).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        startDateField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        startDateField.setPreferredSize(new Dimension(100, 30));
        
        filterPanel.add(new JLabel("Au:"));
        endDateField = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        endDateField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        endDateField.setPreferredSize(new Dimension(100, 30));
        
        final JButton filterBtn = createActionButton("🔍", "Filtrer", PRIMARY_COLOR);
        filterBtn.setPreferredSize(new Dimension(100, 35));
        filterBtn.addActionListener(e -> filterByDate());
        
        filterPanel.add(filterBtn);
        
        final JButton todayBtn = createActionButton("📅", "Aujourd'hui", SECONDARY_COLOR);
        todayBtn.setPreferredSize(new Dimension(100, 35));
        todayBtn.addActionListener(e -> setToday());
        
        filterPanel.add(todayBtn);
        
        final JButton weekBtn = createActionButton("📆", "Cette semaine", SECONDARY_COLOR);
        weekBtn.setPreferredSize(new Dimension(120, 35));
        weekBtn.addActionListener(e -> setThisWeek());
        
        filterPanel.add(weekBtn);
        
        final JButton monthBtn = createActionButton("📅", "Ce mois", SECONDARY_COLOR);
        monthBtn.setPreferredSize(new Dimension(100, 35));
        monthBtn.addActionListener(e -> setThisMonth());
        
        filterPanel.add(monthBtn);
        
        return filterPanel;
    }
    
    private JPanel createStatsPanel() {
        final JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 20, 5));
        
        // Calcul des statistiques
        final double totalSales = 1245000;
        final int nbSales = 45;
        final double avgSales = totalSales / nbSales;
        
        totalSalesLabel = new JLabel(formatPrice(totalSales));
        avgSalesLabel = new JLabel(formatPrice(avgSales));
        nbSalesLabel = new JLabel(String.valueOf(nbSales));
        
        statsPanel.add(createStatBox("💰 Chiffre d'affaires", totalSalesLabel.getText(), ACCENT_COLOR));
        statsPanel.add(createStatBox("📊 Nombre de ventes", nbSalesLabel.getText(), PRIMARY_COLOR));
        statsPanel.add(createStatBox("📈 Panier moyen", avgSalesLabel.getText(), WARNING_COLOR));
        statsPanel.add(createStatBox("🏆 Meilleur jour", "Samedi", DANGER_COLOR));
        
        return statsPanel;
    }
    
    private JPanel createStatBox(final String title, final String value, final Color color) {
        final JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        final JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleLabel.setForeground(TEXT_COLOR);
        
        final JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLabel.setForeground(color);
        
        panel.add(titleLabel);
        panel.add(valueLabel);
        
        return panel;
    }
    
    private JScrollPane createSalesTable() {
        final String[] columns = {"Date", "N° Facture", "Client", "Montant", "Mode paiement", "Statut"};
        final Object[][] data = {
            {"15/02/2025 14:30", "INV-202502-000001", "Dupont Jean", "540 000 FCFA", "Carte", "✓ Terminé"},
            {"15/02/2025 11:15", "INV-202502-000002", "Martin Sophie", "276 000 FCFA", "Espèces", "✓ Terminé"},
            {"14/02/2025 16:45", "INV-202502-000003", "Bernard Pierre", "150 000 FCFA", "Mobile Money", "✓ Terminé"},
            {"14/02/2025 10:20", "INV-202502-000004", "Petit Lucas", "106 800 FCFA", "Carte", "✓ Terminé"},
            {"13/02/2025 15:30", "INV-202502-000005", "Dubois Marie", "85 500 FCFA", "Espèces", "✓ Terminé"},
            {"13/02/2025 09:45", "INV-202502-000006", "Moreau Julie", "234 000 FCFA", "Carte", "✓ Terminé"},
            {"12/02/2025 14:00", "INV-202502-000007", "Dupont Jean", "128 000 FCFA", "Mobile Money", "✓ Terminé"},
            {"12/02/2025 11:30", "INV-202502-000008", "Lefebvre Paul", "92 000 FCFA", "Espèces", "✓ Terminé"},
            {"11/02/2025 16:15", "INV-202502-000009", "Garcia Maria", "345 000 FCFA", "Carte", "✓ Terminé"},
            {"11/02/2025 10:00", "INV-202502-000010", "Robin Thomas", "67 500 FCFA", "Espèces", "✓ Terminé"},
        };
        
        salesTableModel = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(final int row, final int column) {
                return false;
            }
        };
        
        salesTable = new JTable(salesTableModel);
        salesTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        salesTable.setRowHeight(35);
        salesTable.setShowGrid(false);
        salesTable.setIntercellSpacing(new Dimension(0, 0));
        salesTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        salesTable.addMouseListener(new MouseInputAdapter() {
            @SuppressWarnings("override")
            public void mouseClicked(final MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showSaleDetail();
                }
            }
        });
        
        final JTableHeader header = salesTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 38));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        final JScrollPane scrollPane = new JScrollPane(salesTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private void showSaleDetail() {
        final int selectedRow = salesTable.getSelectedRow();
        if (selectedRow >= 0) {
            final String invoiceNum = (String) salesTable.getValueAt(selectedRow, 1);
            final String customer = (String) salesTable.getValueAt(selectedRow, 2);
            final String amount = (String) salesTable.getValueAt(selectedRow, 3);
            
            final String detail = String.format("""
                                          \ud83d\udccb D\u00c9TAIL DE LA VENTE
                                          
                                          Facture: %s
                                          Date: %s
                                          Client: %s
                                          Montant total: %s
                                          Mode paiement: %s
                                          
                                          Produits vendus:
                                          - Ordinateur Portable HP x1: 450 000 FCFA
                                          - Souris Sans Fil x2: 50 000 FCFA
                                          - Clavier M\u00e9canique x1: 65 000 FCFA
                                          
                                          Sous-total: 565 000 FCFA
                                          TVA (20%%): 113 000 FCFA
                                          TOTAL: 678 000 FCFA""",
                invoiceNum,
                salesTable.getValueAt(selectedRow, 0),
                customer,
                amount,
                salesTable.getValueAt(selectedRow, 4)
            );
            
            JOptionPane.showMessageDialog(parent, detail, 
                "Détail de la vente", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void filterByDate() {
        final String startDate = startDateField.getText();
        final String endDate = endDateField.getText();
        
        JOptionPane.showMessageDialog(parent, 
            "Filtrage des ventes du " + startDate + " au " + endDate, 
            "Filtrage", JOptionPane.INFORMATION_MESSAGE);
        
        // Mettre à jour les statistiques
        totalSalesLabel.setText("1 245 000 FCFA");
        avgSalesLabel.setText("27 667 FCFA");
        nbSalesLabel.setText("45");
        
        parent.showNotification("Données filtrées", PRIMARY_COLOR);
    }
    
    private void setToday() {
        startDateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        endDateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        filterByDate();
    }
    
    private void setThisWeek() {
        final LocalDate today = LocalDate.now();
        final LocalDate monday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        startDateField.setText(monday.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        endDateField.setText(today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        filterByDate();
    }
    
    private void setThisMonth() {
        final LocalDate today = LocalDate.now();
        final LocalDate firstDay = today.withDayOfMonth(1);
        startDateField.setText(firstDay.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        endDateField.setText(today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        filterByDate();
    }
    
    private void exportReport() {
        final JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exporter le rapport");
        
        if (fileChooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(parent, 
                "Rapport exporté avec succès!\n" + fileChooser.getSelectedFile().getPath(), 
                "Export", JOptionPane.INFORMATION_MESSAGE);
            parent.showNotification("Rapport exporté", ACCENT_COLOR);
        }
    }
    
    private void printReport() {
        JOptionPane.showMessageDialog(parent, 
            "Préparation de l'impression du rapport...", 
            "Impression", JOptionPane.INFORMATION_MESSAGE);
        parent.showNotification("Document envoyé à l'imprimante", PRIMARY_COLOR);
    }
    
    private void refreshData() {
        parent.showNotification("Données actualisées", SECONDARY_COLOR);
    }
    
    private String formatPrice(final double price) {
        return String.format("%,.0f FCFA", price).replace(",", " ");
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
            @SuppressWarnings("override")
            public void mouseEntered(final MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @SuppressWarnings("override")
            public void mouseExited(final MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}