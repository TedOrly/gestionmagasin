package view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

/**
 * Panneau de gestion des fournisseurs avec CRUD complet
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 2.1
 */
public class SuppliersPanel extends JPanel {
    
    // Palette de couleurs professionnelle harmonisée avec admin.java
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
    private static final Color DANGER_LIGHT = new Color(236, 112, 99);       // Rouge clair
    private static final Color INFO_COLOR = new Color(52, 152, 219);         // Bleu info
    
    // Couleurs de fond
    private static final Color CONTENT_BACKGROUND = new Color(236, 240, 241); // Fond gris très clair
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
    private static final Font SUBTITLE_FONT = new Font("Segoe UI Light", Font.PLAIN, 14);
    private static final Font TABLE_HEADER_FONT = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font TABLE_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 11);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font INPUT_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel resultCountLabel;
    private JLabel totalSuppliersLabel;
    private JLabel activeSuppliersLabel;
    private JLabel totalOutstandingLabel;
    private JComboBox<String> statusFilter;
    private JComboBox<String> cityFilter;
    private final admin parent;
    
    // Liste des fournisseurs en mémoire
    @SuppressWarnings("FieldMayBeFinal")
    private List<Supplier> suppliersList;
    
    public SuppliersPanel(admin parent, String username, String role) {
        this.parent = parent;
        this.suppliersList = new ArrayList<>();
        initializeSuppliers();
        
        setLayout(new BorderLayout(0, 15));
        setBackground(CONTENT_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Initialiser les labels avant de les utiliser
        totalSuppliersLabel = new JLabel("0");
        activeSuppliersLabel = new JLabel("0");
        totalOutstandingLabel = new JLabel("0 FCFA");
        
        // En-tête avec boutons
        JPanel header = createEnhancedHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createEnhancedSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des fournisseurs
        JScrollPane scrollPane = createEnhancedSuppliersTable();
        add(scrollPane, BorderLayout.CENTER);
        
        // Panneau de statistiques
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.SOUTH);
        
        // Charger les données dans le tableau
        loadSuppliersToTable();
    }
    
    private void initializeSuppliers() {
        suppliersList.add(new Supplier(1, "F001", "Tech Distribution", "Jean Dupont", 
            "01 23 45 67 89", "contact@techdistrib.com", "123 Rue de Paris", "Paris", "France", 
            "www.techdistrib.com", 1500000, true));
        suppliersList.add(new Supplier(2, "F002", "Mobilier Pro", "Marie Martin", 
            "01 98 76 54 32", "contact@mobilierpro.com", "45 Avenue de la République", "Lyon", "France", 
            "www.mobilierpro.com", 850000, true));
        suppliersList.add(new Supplier(3, "F003", "Lighting Solutions", "Pierre Durand", 
            "01 45 67 89 10", "info@lightingsol.com", "8 Boulevard National", "Marseille", "France", 
            "www.lightingsol.com", 2300000, true));
        suppliersList.add(new Supplier(4, "F004", "Alimenta SARL", "Sophie Bernard", 
            "01 34 56 78 90", "contact@alimenta.com", "15 Rue Victor Hugo", "Bordeaux", "France", 
            "www.alimenta.com", 450000, true));
        suppliersList.add(new Supplier(5, "F005", "Hygiène Plus", "Lucas Petit", 
            "01 56 78 90 12", "info@hygieneplus.com", "3 Place de la Mairie", "Lille", "France", 
            "www.hygieneplus.com", 0, false));
        suppliersList.add(new Supplier(6, "F006", "Electro World", "Julie Moreau", 
            "01 67 89 01 23", "contact@electroworld.com", "42 Rue Gambetta", "Toulouse", "France", 
            "www.electroworld.com", 1250000, true));
        suppliersList.add(new Supplier(7, "F007", "Papeterie Moderne", "Paul Lefebvre", 
            "01 78 90 12 34", "paul@papeterie.com", "7 Rue de la Gare", "Nantes", "France", 
            "www.papeterie.com", 320000, true));
        suppliersList.add(new Supplier(8, "F008", "Import Export SARL", "Maria Garcia", 
            "01 89 01 23 45", "contact@importexport.com", "18 Avenue Jean Jaurès", "Strasbourg", "France", 
            "www.importexport.com", 0, false));
    }
    
    private JPanel createEnhancedHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        // Titre avec sous-titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel title = new JLabel("🚚 Gestion des fournisseurs");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        JLabel subtitle = new JLabel("Gérez vos partenaires commerciaux et suivez vos commandes");
        subtitle.setFont(SUBTITLE_FONT);
        subtitle.setForeground(TEXT_SECONDARY);
        
        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(subtitle, BorderLayout.SOUTH);
        
        // Panneau de boutons avec design moderne
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        buttonPanel.setOpaque(false);
        
        JButton addBtn = createEnhancedButton("➕", "Nouveau", PRIMARY_COLOR, PRIMARY_DARK);
        JButton editBtn = createEnhancedButton("✏️", "Modifier", SECONDARY_COLOR, SECONDARY_LIGHT);
        JButton deleteBtn = createEnhancedButton("🗑️", "Supprimer", DANGER_COLOR, DANGER_LIGHT);
        JButton historyBtn = createEnhancedButton("📜", "Commandes", ACCENT_COLOR, ACCENT_LIGHT);
        JButton orderBtn = createEnhancedButton("📦", "Nouvelle commande", WARNING_COLOR, new Color(243, 156, 18));
        JButton refreshBtn = createEnhancedButton("🔄", "Actualiser", INFO_COLOR, PRIMARY_DARK);
        
        addBtn.addActionListener(e -> showAddSupplierDialog());
        editBtn.addActionListener(e -> editSupplier());
        deleteBtn.addActionListener(e -> deleteSupplier());
        historyBtn.addActionListener(e -> showOrderHistory());
        orderBtn.addActionListener(e -> createNewOrder());
        refreshBtn.addActionListener(e -> refreshTable());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(orderBtn);
        buttonPanel.add(refreshBtn);
        
        header.add(titlePanel, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createEnhancedSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(15, 0));
        searchPanel.setOpaque(false);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        // Panneau de filtres
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);
        
        // Filtre par statut
        filterPanel.add(new JLabel("📊 Statut:"));
        statusFilter = new JComboBox<>(new String[]{"Tous", "Actifs", "Inactifs"});
        statusFilter.setFont(INPUT_FONT);
        statusFilter.setPreferredSize(new Dimension(120, 35));
        statusFilter.addActionListener(e -> filterSuppliers());
        
        // Filtre par ville
        filterPanel.add(new JLabel("📍 Ville:"));
        cityFilter = new JComboBox<>(new String[]{"Toutes", "Paris", "Lyon", "Marseille", "Bordeaux", "Lille", "Toulouse", "Nantes", "Strasbourg"});
        cityFilter.setFont(INPUT_FONT);
        cityFilter.setPreferredSize(new Dimension(120, 35));
        cityFilter.addActionListener(e -> filterSuppliers());
        
        // Champ de recherche
        searchField = new JTextField();
        searchField.setFont(INPUT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher par nom, contact, téléphone ou email...");
        
        JButton searchBtn = createEnhancedButton("🔍", "Rechercher", PRIMARY_COLOR, PRIMARY_DARK);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchSuppliers());
        
        // Résultats de recherche
        resultCountLabel = new JLabel(suppliersList.size() + " fournisseurs");
        resultCountLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        resultCountLabel.setForeground(TEXT_SECONDARY);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        rightPanel.setOpaque(false);
        rightPanel.add(resultCountLabel);
        rightPanel.add(searchBtn);
        
        searchPanel.add(filterPanel, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(rightPanel, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    private JScrollPane createEnhancedSuppliersTable() {
        String[] columns = {"ID", "Code", "Nom", "Contact", "Téléphone", "Email", "Ville", "Encours", "Statut"};
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                
                String status = (String) getValueAt(row, 8);
                double outstanding = 0;
                try {
                    String outstandingStr = getValueAt(row, 7).toString();
                    outstandingStr = outstandingStr.replace(" FCFA", "").replace(" ", "");
                    outstanding = Double.parseDouble(outstandingStr);
                } catch (Exception e) {
                    // Ignorer
                }
                
                // Couleurs conditionnelles selon le statut
                if (status.contains("✗") || status.contains("Inactif")) {
                    comp.setBackground(new Color(255, 235, 238)); // Rouge très clair
                    if (column == 8) comp.setForeground(DANGER_COLOR);
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                    if (column == 8) comp.setForeground(SUCCESS_COLOR);
                }
                
                // Coloration de l'encours
                if (column == 7) {
                    if (outstanding > 1000000) {
                        comp.setForeground(DANGER_COLOR);
                    } else if (outstanding > 500000) {
                        comp.setForeground(WARNING_COLOR);
                    } else if (outstanding > 0) {
                        comp.setForeground(PRIMARY_COLOR);
                    } else {
                        comp.setForeground(TEXT_SECONDARY);
                    }
                }
                
                // Centrer certaines colonnes
                if (column == 0 || column == 7 || column == 8) {
                    ((JLabel) comp).setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    ((JLabel) comp).setHorizontalAlignment(SwingConstants.LEFT);
                }
                
                return comp;
            }
        };
        
        table.setFont(TABLE_FONT);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(232, 242, 254));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Double-clic pour voir les détails
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showSupplierDetails();
                }
            }
        });
        
        // Personnalisation de l'en-tête
        JTableHeader header = table.getTableHeader();
        header.setFont(TABLE_HEADER_FONT);
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(100, 45));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        // Définir les largeurs de colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(150);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(200);
        table.getColumnModel().getColumn(6).setPreferredWidth(100);
        table.getColumnModel().getColumn(7).setPreferredWidth(120);
        table.getColumnModel().getColumn(8).setPreferredWidth(80);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 0, 5));
        
        int totalSuppliers = suppliersList.size();
        int activeSuppliers = countActiveSuppliers();
        double totalOutstanding = calculateTotalOutstanding();
        int totalOrders = 24; // Simulé
        
        totalSuppliersLabel.setText(String.valueOf(totalSuppliers));
        activeSuppliersLabel.setText(String.valueOf(activeSuppliers));
        totalOutstandingLabel.setText(formatPrice(totalOutstanding));
        
        statsPanel.add(createStatCard("🚚 Total fournisseurs", totalSuppliersLabel.getText(), PRIMARY_COLOR));
        statsPanel.add(createStatCard("✅ Fournisseurs actifs", activeSuppliersLabel.getText(), SUCCESS_COLOR));
        statsPanel.add(createStatCard("📦 Commandes en cours", String.valueOf(totalOrders), WARNING_COLOR));
        statsPanel.add(createStatCard("💰 Encours total", totalOutstandingLabel.getText(), ACCENT_COLOR));
        
        return statsPanel;
    }
    
    private JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel(new GridLayout(2, 1, 0, 5));
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        labelLabel.setForeground(TEXT_SECONDARY);
        
        card.add(valueLabel);
        card.add(labelLabel);
        
        return card;
    }
    
    private int countActiveSuppliers() {
        int count = 0;
        for (Supplier s : suppliersList) {
            if (s.isActive()) count++;
        }
        return count;
    }
    
    private double calculateTotalOutstanding() {
        double total = 0;
        for (Supplier s : suppliersList) {
            total += s.getOutstandingBalance();
        }
        return total;
    }
    
    private void loadSuppliersToTable() {
        tableModel.setRowCount(0);
        for (Supplier s : suppliersList) {
            tableModel.addRow(new Object[]{
                s.getId(),
                s.getCode(),
                s.getName(),
                s.getContactPerson(),
                s.getPhone(),
                s.getEmail(),
                s.getCity(),
                formatPrice(s.getOutstandingBalance()),
                s.isActive() ? "✓ Actif" : "✗ Inactif"
            });
        }
        updateResultCount();
        updateStats();
    }
    
    private void updateStats() {
        totalSuppliersLabel.setText(String.valueOf(suppliersList.size()));
        activeSuppliersLabel.setText(String.valueOf(countActiveSuppliers()));
        totalOutstandingLabel.setText(formatPrice(calculateTotalOutstanding()));
    }
    
    private void updateResultCount() {
        if (resultCountLabel != null) {
            resultCountLabel.setText(tableModel.getRowCount() + " fournisseurs");
        }
    }
    
    private String formatPrice(double price) {
        return String.format("%,.0f FCFA", price).replace(",", " ");
    }
    
    private void filterSuppliers() {
        String status = (String) statusFilter.getSelectedItem();
        String city = (String) cityFilter.getSelectedItem();
        String search = searchField.getText().trim().toLowerCase();
        
        List<Supplier> filtered = new ArrayList<>();
        
        for (Supplier s : suppliersList) {
            boolean matchStatus = status.equals("Tous") || 
                (status.equals("Actifs") && s.isActive()) ||
                (status.equals("Inactifs") && !s.isActive());
            
            boolean matchCity = city.equals("Toutes") || s.getCity().equals(city);
            
            boolean matchSearch = search.isEmpty() || 
                                 s.getCode().toLowerCase().contains(search) ||
                                 s.getName().toLowerCase().contains(search) ||
                                 s.getContactPerson().toLowerCase().contains(search) ||
                                 s.getPhone().contains(search) ||
                                 s.getEmail().toLowerCase().contains(search);
            
            if (matchStatus && matchCity && matchSearch) {
                filtered.add(s);
            }
        }
        
        displaySuppliers(filtered);
        parent.showNotification("Filtrage appliqué: " + filtered.size() + " résultats", PRIMARY_COLOR);
    }
    
    private void displaySuppliers(List<Supplier> suppliers) {
        tableModel.setRowCount(0);
        for (Supplier s : suppliers) {
            tableModel.addRow(new Object[]{
                s.getId(),
                s.getCode(),
                s.getName(),
                s.getContactPerson(),
                s.getPhone(),
                s.getEmail(),
                s.getCity(),
                formatPrice(s.getOutstandingBalance()),
                s.isActive() ? "✓ Actif" : "✗ Inactif"
            });
        }
        updateResultCount();
    }
    
    private void showAddSupplierDialog() {
        JDialog dialog = new JDialog(parent, "➕ Ajouter un fournisseur", true);
        dialog.setSize(600, 700);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(null);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Enregistrer", ACCENT_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveSupplier(formPanel, null, -1)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Nouveau fournisseur", ACCENT_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editSupplier() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int supplierId = (int) table.getValueAt(selectedRow, 0);
            Supplier supplier = findSupplierById(supplierId);
            
            if (supplier != null) {
                showEditSupplierDialog(supplier, selectedRow);
            }
        } else {
            showWarningDialog("Veuillez sélectionner un fournisseur à modifier");
        }
    }
    
    private void showEditSupplierDialog(Supplier supplier, int rowIndex) {
        JDialog dialog = new JDialog(parent, "✏️ Modifier le fournisseur", true);
        dialog.setSize(600, 700);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(supplier);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Mettre à jour", SECONDARY_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveSupplier(formPanel, supplier, rowIndex)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Modifier le fournisseur", SECONDARY_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private JPanel createFormPanel(Supplier supplier) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        
        String[] labels = {
            "Code fournisseur:", "Nom société:", "Personne contact:", 
            "Téléphone:", "Email:", "Adresse:", "Ville:", "Pays:",
            "Site web:", "N° TVA:", "Conditions paiement:", "Encours initial (FCFA):"
        };
        
        JComponent[] fields = new JComponent[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setOpaque(false);
            
            JLabel label = new JLabel(labels[i]);
            label.setFont(LABEL_FONT);
            label.setPreferredSize(new Dimension(150, 30));
            label.setForeground(TEXT_PRIMARY);
            
            if (i == labels.length - 1) { // Encours
                JTextField field = new JTextField();
                field.setFont(INPUT_FONT);
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
                if (supplier != null) {
                    field.setText(String.valueOf((int)supplier.getOutstandingBalance()));
                } else {
                    field.setText("0");
                }
                fields[i] = field;
                row.add(field, BorderLayout.CENTER);
            } else if (i == 10) { // Conditions paiement
                JComboBox<String> paymentCombo = new JComboBox<>(new String[]{
                    "Paiement comptant", "30 jours", "45 jours", "60 jours", "90 jours"
                });
                paymentCombo.setFont(INPUT_FONT);
                if (supplier != null) {
                    paymentCombo.setSelectedItem(supplier.getPaymentTerms());
                }
                fields[i] = paymentCombo;
                row.add(paymentCombo, BorderLayout.CENTER);
            } else {
                JTextField field = new JTextField();
                field.setFont(INPUT_FONT);
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
                
                // Pré-remplir si modification
                if (supplier != null) {
                    String[] values = getSupplierValues(supplier);
                    if (i < values.length) {
                        field.setText(values[i]);
                    }
                } else {
                    // Valeurs par défaut pour ajout
                    if (i == 0) {
                        field.setText("F" + String.format("%03d", suppliersList.size() + 1));
                    }
                }
                fields[i] = field;
                row.add(field, BorderLayout.CENTER);
            }
            
            row.add(label, BorderLayout.WEST);
            panel.add(row, gbc);
        }
        
        // Statut
        JPanel statusRow = new JPanel(new BorderLayout(10, 0));
        statusRow.setOpaque(false);
        JLabel statusLabel = new JLabel("Statut:");
        statusLabel.setFont(LABEL_FONT);
        statusLabel.setPreferredSize(new Dimension(150, 30));
        
        JCheckBox statusCheck = new JCheckBox("Fournisseur actif");
        statusCheck.setFont(INPUT_FONT);
        statusCheck.setOpaque(false);
        if (supplier != null) {
            statusCheck.setSelected(supplier.isActive());
        } else {
            statusCheck.setSelected(true);
        }
        
        statusRow.add(statusLabel, BorderLayout.WEST);
        statusRow.add(statusCheck, BorderLayout.CENTER);
        panel.add(statusRow, gbc);
        
        return panel;
    }
    
    private String[] getSupplierValues(Supplier s) {
        return new String[]{
            s.getCode(),
            s.getName(),
            s.getContactPerson(),
            s.getPhone(),
            s.getEmail(),
            s.getAddress(),
            s.getCity(),
            s.getCountry(),
            s.getWebsite(),
            s.getTaxId(),
            s.getPaymentTerms()
        };
    }
    
    private boolean validateAndSaveSupplier(JPanel formPanel, Supplier existingSupplier, int rowIndex) {
        Component[] components = ((JPanel) ((JScrollPane) formPanel.getParent()).getViewport().getView()).getComponents();
        List<JTextField> textFields = new ArrayList<>();
        JComboBox<String> paymentCombo = null;
        JCheckBox statusCheck = null;
        
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel row = (JPanel) comp;
                Component center = ((BorderLayout) row.getLayout()).getLayoutComponent(BorderLayout.CENTER);
                if (center instanceof JTextField) {
                    textFields.add((JTextField) center);
                } else if (center instanceof JComboBox) {
                    paymentCombo = (JComboBox<String>) center;
                } else if (center instanceof JCheckBox) {
                    statusCheck = (JCheckBox) center;
                }
            }
        }
        
        // Validation des champs obligatoires
        if (textFields.get(0).getText().trim().isEmpty() || // Code
            textFields.get(1).getText().trim().isEmpty()) { // Nom
            showErrorDialog("Le code et le nom du fournisseur sont obligatoires");
            return false;
        }
        
        try {
            String code = textFields.get(0).getText().trim();
            String name = textFields.get(1).getText().trim();
            String contact = textFields.get(2).getText().trim();
            String phone = textFields.get(3).getText().trim();
            String email = textFields.get(4).getText().trim();
            String address = textFields.get(5).getText().trim();
            String city = textFields.get(6).getText().trim();
            String country = textFields.get(7).getText().trim();
            String website = textFields.get(8).getText().trim();
            String taxId = textFields.get(9).getText().trim();
            String paymentTerms = paymentCombo != null ? (String) paymentCombo.getSelectedItem() : "Paiement comptant";
            double outstanding = Double.parseDouble(textFields.get(10).getText().trim());
            boolean active = statusCheck != null && statusCheck.isSelected();
            
            if (existingSupplier == null) {
                // Ajout
                int newId = suppliersList.size() + 1;
                Supplier newSupplier = new Supplier(newId, code, name, contact, phone, email, 
                    address, city, country, website, outstanding, active);
                newSupplier.setTaxId(taxId);
                newSupplier.setPaymentTerms(paymentTerms);
                suppliersList.add(newSupplier);
                loadSuppliersToTable();
                showSuccessDialog("Fournisseur ajouté avec succès!\nNom: " + name);
                parent.showNotification("Fournisseur ajouté: " + name, ACCENT_COLOR);
            } else {
                // Modification
                existingSupplier.setCode(code);
                existingSupplier.setName(name);
                existingSupplier.setContactPerson(contact);
                existingSupplier.setPhone(phone);
                existingSupplier.setEmail(email);
                existingSupplier.setAddress(address);
                existingSupplier.setCity(city);
                existingSupplier.setCountry(country);
                existingSupplier.setWebsite(website);
                existingSupplier.setTaxId(taxId);
                existingSupplier.setPaymentTerms(paymentTerms);
                existingSupplier.setOutstandingBalance(outstanding);
                existingSupplier.setActive(active);
                
                // Mise à jour du tableau
                updateTableRow(rowIndex, existingSupplier);
                showSuccessDialog("Fournisseur modifié avec succès!");
                parent.showNotification("Fournisseur modifié: " + name, SECONDARY_COLOR);
            }
            
            filterSuppliers(); // Rafraîchir les filtres
            updateStats();
            return true;
            
        } catch (NumberFormatException ex) {
            showErrorDialog("L'encours doit être un nombre valide");
            return false;
        }
    }
    
    private void updateTableRow(int row, Supplier s) {
        tableModel.setValueAt(s.getCode(), row, 1);
        tableModel.setValueAt(s.getName(), row, 2);
        tableModel.setValueAt(s.getContactPerson(), row, 3);
        tableModel.setValueAt(s.getPhone(), row, 4);
        tableModel.setValueAt(s.getEmail(), row, 5);
        tableModel.setValueAt(s.getCity(), row, 6);
        tableModel.setValueAt(formatPrice(s.getOutstandingBalance()), row, 7);
        tableModel.setValueAt(s.isActive() ? "✓ Actif" : "✗ Inactif", row, 8);
    }
    
    private JPanel createDialogHeader(String title, Color color) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(color);
        header.setPreferredSize(new Dimension(header.getWidth(), 50));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_WHITE);
        
        header.add(titleLabel, BorderLayout.WEST);
        
        return header;
    }
    
    private JButton createDialogButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(TEXT_WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        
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
    
    private void deleteSupplier() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String supplierName = (String) table.getValueAt(selectedRow, 2);
            int supplierId = (int) table.getValueAt(selectedRow, 0);
            String outstandingStr = table.getValueAt(selectedRow, 7).toString().replace(" FCFA", "").replace(" ", "");
            double outstanding = 0;
            try {
                outstanding = Double.parseDouble(outstandingStr);
            } catch (NumberFormatException e) {
                // Ignorer
            }
            
            if (outstanding > 0) {
                int confirm = JOptionPane.showConfirmDialog(parent,
                    "<html><div style='text-align: center; padding: 10px;'>" +
                    "<h3 style='color: #e74c3c;'>⚠️ Attention - Encours non nul</h3>" +
                    "<p>Ce fournisseur a un encours de <b>" + formatPrice(outstanding) + "</b></p>" +
                    "<p>Êtes-vous sûr de vouloir le supprimer ?</p>" +
                    "</div></html>",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            } else {
                int confirm = JOptionPane.showConfirmDialog(parent,
                    "<html><div style='text-align: center; padding: 10px;'>" +
                    "<h3 style='color: #e74c3c;'>⚠️ Confirmation de suppression</h3>" +
                    "<p>Êtes-vous sûr de vouloir supprimer le fournisseur :</p>" +
                    "<p><b>" + supplierName + "</b></p>" +
                    "<p style='color: #7f8c8d; font-size: 11px;'>Cette action est irréversible !</p>" +
                    "</div></html>",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            
            Supplier supplierToRemove = findSupplierById(supplierId);
            if (supplierToRemove != null) {
                suppliersList.remove(supplierToRemove);
            }
            
            loadSuppliersToTable();
            showSuccessDialog("Fournisseur supprimé avec succès!");
            parent.showNotification("Fournisseur supprimé: " + supplierName, DANGER_COLOR);
            
        } else {
            showWarningDialog("Veuillez sélectionner un fournisseur à supprimer");
        }
    }
    
    private void showOrderHistory() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String supplierName = (String) table.getValueAt(selectedRow, 2);
            int supplierId = (int) table.getValueAt(selectedRow, 0);
            Supplier supplier = findSupplierById(supplierId);
            
            JDialog dialog = new JDialog(parent, "📜 Historique des commandes - " + supplierName, true);
            dialog.setSize(900, 500);
            dialog.setLocationRelativeTo(parent);
            dialog.setLayout(new BorderLayout());
            
            // En-tête avec informations fournisseur
            JPanel headerPanel = new JPanel(new GridLayout(1, 4, 10, 0));
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            headerPanel.add(createInfoBox("Code", supplier.getCode(), Color.WHITE));
            headerPanel.add(createInfoBox("Contact", supplier.getContactPerson(), Color.WHITE));
            headerPanel.add(createInfoBox("Téléphone", supplier.getPhone(), Color.WHITE));
            headerPanel.add(createInfoBox("Encours", formatPrice(supplier.getOutstandingBalance()), Color.WHITE));
            
            // Tableau des commandes
            String[] columns = {"N° Commande", "Date commande", "Date réception", "Montant", "Statut", "Actions"};
            Object[][] data = {
                {"CMD001", "15/01/2025", "20/01/2025", "450 000 FCFA", "✓ Reçue", "📄"},
                {"CMD005", "10/01/2025", "15/01/2025", "230 000 FCFA", "✓ Reçue", "📄"},
                {"CMD012", "05/02/2025", "-", "780 000 FCFA", "⏳ En cours", "📄"},
                {"CMD018", "01/02/2025", "-", "125 000 FCFA", "⏳ En attente", "📄"},
                {"CMD025", "28/01/2025", "05/02/2025", "560 000 FCFA", "✓ Reçue", "📄"},
                {"CMD031", "20/01/2025", "-", "890 000 FCFA", "⏳ En cours", "📄"},
            };
            
            JTable historyTable = new JTable(data, columns) {
                @Override
                public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                    Component comp = super.prepareRenderer(renderer, row, column);
                    
                    if (column == 4) {
                        String status = (String) getValueAt(row, 4);
                        if (status.contains("Reçue")) {
                            comp.setForeground(SUCCESS_COLOR);
                        } else if (status.contains("En cours")) {
                            comp.setForeground(PRIMARY_COLOR);
                        } else {
                            comp.setForeground(WARNING_COLOR);
                        }
                    }
                    
                    return comp;
                }
            };
            
            historyTable.setFont(TABLE_FONT);
            historyTable.setRowHeight(35);
            historyTable.setShowGrid(false);
            
            JTableHeader historyHeader = historyTable.getTableHeader();
            historyHeader.setFont(TABLE_HEADER_FONT);
            historyHeader.setBackground(ACCENT_COLOR);
            historyHeader.setForeground(Color.WHITE);
            
            JScrollPane scrollPane = new JScrollPane(historyTable);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            // Résumé des commandes
            JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 10, 0));
            summaryPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT), 
                "Résumé des commandes",
                TitledBorder.LEFT, 
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                TEXT_PRIMARY
            ));
            summaryPanel.setBackground(CARD_BACKGROUND);
            
            summaryPanel.add(createSummaryBox("Total commandes", "6", PRIMARY_COLOR));
            summaryPanel.add(createSummaryBox("Montant total", "3 035 000 FCFA", ACCENT_COLOR));
            summaryPanel.add(createSummaryBox("Délai moyen", "5 jours", WARNING_COLOR));
            
            JPanel southPanel = new JPanel(new BorderLayout());
            southPanel.add(summaryPanel, BorderLayout.NORTH);
            
            // Bouton nouvelle commande
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setBackground(CARD_BACKGROUND);
            
            JButton newOrderBtn = new JButton("➕ Nouvelle commande");
            newOrderBtn.setBackground(ACCENT_COLOR);
            newOrderBtn.setForeground(Color.WHITE);
            newOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            newOrderBtn.setBorderPainted(false);
            newOrderBtn.setFocusPainted(false);
            newOrderBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            newOrderBtn.addActionListener(e -> {
                dialog.dispose();
                createNewOrderForSupplier(supplierName);
            });
            
            buttonPanel.add(newOrderBtn);
            southPanel.add(buttonPanel, BorderLayout.CENTER);
            
            dialog.add(headerPanel, BorderLayout.NORTH);
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(southPanel, BorderLayout.SOUTH);
            
            dialog.setVisible(true);
        } else {
            showWarningDialog("Veuillez sélectionner un fournisseur");
        }
    }
    
    private JPanel createInfoBox(String label, String value, Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 5));
        panel.setOpaque(false);
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        labelLabel.setForeground(new Color(255, 255, 255, 200));
        
        panel.add(valueLabel);
        panel.add(labelLabel);
        
        return panel;
    }
    
    private JPanel createSummaryBox(String label, String value, Color color) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 5));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        labelLabel.setForeground(TEXT_SECONDARY);
        
        panel.add(valueLabel);
        panel.add(labelLabel);
        
        return panel;
    }
    
    private void createNewOrder() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String supplierName = (String) table.getValueAt(selectedRow, 2);
            createNewOrderForSupplier(supplierName);
        } else {
            showWarningDialog("Veuillez sélectionner un fournisseur");
        }
    }
    
    private void createNewOrderForSupplier(String supplierName) {
        JDialog dialog = new JDialog(parent, "📦 Nouvelle commande - " + supplierName, true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_BACKGROUND);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        
        String[] labels = {"Date commande:", "Date livraison souhaitée:", "Mode de paiement:", "Notes:"};
        JComponent[] fields = new JComponent[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setOpaque(false);
            
            JLabel label = new JLabel(labels[i]);
            label.setFont(LABEL_FONT);
            label.setPreferredSize(new Dimension(180, 30));
            
            if (i == 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                JTextField dateField = new JTextField(sdf.format(new Date()));
                dateField.setEditable(false);
                dateField.setBackground(new Color(240, 240, 240));
                fields[i] = dateField;
                row.add(dateField, BorderLayout.CENTER);
            } else if (i == 1) {
                JTextField dateField = new JTextField();
                dateField.putClientProperty("JTextField.placeholderText", "JJ/MM/AAAA");
                fields[i] = dateField;
                row.add(dateField, BorderLayout.CENTER);
            } else if (i == 2) {
                JComboBox<String> paymentCombo = new JComboBox<>(new String[]{
                    "Paiement comptant", "30 jours", "45 jours", "60 jours"
                });
                fields[i] = paymentCombo;
                row.add(paymentCombo, BorderLayout.CENTER);
            } else {
                JTextArea notesArea = new JTextArea(3, 20);
                notesArea.setFont(INPUT_FONT);
                notesArea.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1, true));
                JScrollPane notesScroll = new JScrollPane(notesArea);
                fields[i] = notesScroll;
                row.add(notesScroll, BorderLayout.CENTER);
            }
            
            row.add(label, BorderLayout.WEST);
            formPanel.add(row, gbc);
        }
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton createBtn = new JButton("Créer la commande");
        createBtn.setBackground(ACCENT_COLOR);
        createBtn.setForeground(Color.WHITE);
        createBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        createBtn.setBorderPainted(false);
        createBtn.setFocusPainted(false);
        createBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton cancelBtn = new JButton("Annuler");
        cancelBtn.setBackground(Color.GRAY);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        cancelBtn.setBorderPainted(false);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        createBtn.addActionListener(e -> {
            showSuccessDialog("Commande créée avec succès!\nUn email a été envoyé au fournisseur.");
            dialog.dispose();
            parent.showNotification("Nouvelle commande créée", ACCENT_COLOR);
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(createBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Nouvelle commande", ACCENT_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void showSupplierDetails() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int supplierId = (int) table.getValueAt(selectedRow, 0);
            Supplier supplier = findSupplierById(supplierId);
            
            if (supplier != null) {
                String details = String.format("""
                    <html><div style='padding: 15px; font-family: Segoe UI;'>
                        <h2 style='color: #2c3e50;'>📋 Détails du fournisseur</h2>
                        
                        <table style='width: 100%%; margin-top: 15px;'>
                            <tr><td><b>Code:</b></td><td>%s</td></tr>
                            <tr><td><b>Nom société:</b></td><td>%s</td></tr>
                            <tr><td><b>Personne contact:</b></td><td>%s</td></tr>
                            <tr><td><b>Téléphone:</b></td><td>%s</td></tr>
                            <tr><td><b>Email:</b></td><td>%s</td></tr>
                            <tr><td><b>Adresse:</b></td><td>%s</td></tr>
                            <tr><td><b>Ville / Pays:</b></td><td>%s, %s</td></tr>
                            <tr><td><b>Site web:</b></td><td>%s</td></tr>
                            <tr><td><b>N° TVA:</b></td><td>%s</td></tr>
                            <tr><td><b>Conditions paiement:</b></td><td>%s</td></tr>
                            <tr><td><b>Encours:</b></td><td style='color: %s; font-weight: bold;'>%s</td></tr>
                            <tr><td><b>Statut:</b></td><td style='color: %s; font-weight: bold;'>%s</td></tr>
                        </table>
                        
                        <h3 style='color: #2c3e50; margin-top: 20px;'>📊 Statistiques</h3>
                        <table style='width: 100%%;'>
                            <tr><td><b>Total commandes:</b></td><td>24 commandes</td></tr>
                            <tr><td><b>Montant total:</b></td><td>3 450 000 FCFA</td></tr>
                            <tr><td><b>Dernière commande:</b></td><td>15/02/2025</td></tr>
                            <tr><td><b>Délai moyen livraison:</b></td><td>5 jours</td></tr>
                        </table>
                        
                        <p style='margin-top: 20px; text-align: center;'>
                            <button style='background-color: #3498db; color: white; border: none; padding: 8px 20px; border-radius: 5px; margin-right: 10px;'>Voir commandes</button>
                            <button style='background-color: #27ae60; color: white; border: none; padding: 8px 20px; border-radius: 5px;'>Nouvelle commande</button>
                        </p>
                    </div></html>
                    """,
                    supplier.getCode(),
                    supplier.getName(),
                    supplier.getContactPerson(),
                    supplier.getPhone(),
                    supplier.getEmail(),
                    supplier.getAddress(),
                    supplier.getCity(),
                    supplier.getCountry(),
                    supplier.getWebsite(),
                    supplier.getTaxId(),
                    supplier.getPaymentTerms(),
                    supplier.getOutstandingBalance() > 0 ? "#e74c3c" : "#27ae60",
                    formatPrice(supplier.getOutstandingBalance()),
                    supplier.isActive() ? "#27ae60" : "#e74c3c",
                    supplier.isActive() ? "Actif" : "Inactif"
                );
                
                JOptionPane.showMessageDialog(parent, details, 
                    "Détails du fournisseur", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void searchSuppliers() {
        filterSuppliers();
    }
    
    private Supplier findSupplierById(int id) {
        for (Supplier s : suppliersList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
    
    private void refreshTable() {
        loadSuppliersToTable();
        searchField.setText("");
        statusFilter.setSelectedIndex(0);
        cityFilter.setSelectedIndex(0);
        parent.showNotification("Données actualisées", SECONDARY_COLOR);
    }
    
    private JButton createEnhancedButton(String icon, String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(icon + " " + text);
        button.setFont(BUTTON_FONT);
        button.setForeground(TEXT_WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(110, 38));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void showSuccessDialog(String message) {
        JOptionPane.showMessageDialog(parent,
            "<html><div style='text-align: center; padding: 10px; color: #27ae60;'>" +
            "✅ " + message.replace("\n", "<br>") + "</div></html>",
            "Succès",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(parent,
            "<html><div style='text-align: center; padding: 10px; color: #e74c3c;'>" +
            "❌ " + message + "</div></html>",
            "Erreur",
            JOptionPane.ERROR_MESSAGE);
    }
    
    private void showWarningDialog(String message) {
        JOptionPane.showMessageDialog(parent,
            "<html><div style='text-align: center; padding: 10px; color: #f39c12;'>" +
            "⚠️ " + message + "</div></html>",
            "Attention",
            JOptionPane.WARNING_MESSAGE);
    }
    
    // Classe interne Supplier
    private static class Supplier {
        private int id;
        private String code;
        private String name;
        private String contactPerson;
        private String phone;
        private String email;
        private String address;
        private String city;
        private String country;
        private String website;
        private String taxId;
        private String paymentTerms;
        private double outstandingBalance;
        private boolean active;
        
        public Supplier(int id, String code, String name, String contactPerson, 
                       String phone, String email, String address, String city, 
                       String country, String website, double outstandingBalance, 
                       boolean active) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.contactPerson = contactPerson;
            this.phone = phone;
            this.email = email;
            this.address = address;
            this.city = city;
            this.country = country;
            this.website = website;
            this.outstandingBalance = outstandingBalance;
            this.active = active;
            this.paymentTerms = "Paiement comptant";
            this.taxId = "";
        }
        
        // Getters
        public int getId() { return id; }
        public String getCode() { return code; }
        public String getName() { return name; }
        public String getContactPerson() { return contactPerson; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
        public String getAddress() { return address; }
        public String getCity() { return city; }
        public String getCountry() { return country; }
        public String getWebsite() { return website; }
        public String getTaxId() { return taxId; }
        public String getPaymentTerms() { return paymentTerms; }
        public double getOutstandingBalance() { return outstandingBalance; }
        public boolean isActive() { return active; }
        
        // Setters
        public void setCode(String code) { this.code = code; }
        public void setName(String name) { this.name = name; }
        public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setEmail(String email) { this.email = email; }
        public void setAddress(String address) { this.address = address; }
        public void setCity(String city) { this.city = city; }
        public void setCountry(String country) { this.country = country; }
        public void setWebsite(String website) { this.website = website; }
        public void setTaxId(String taxId) { this.taxId = taxId; }
        public void setPaymentTerms(String paymentTerms) { this.paymentTerms = paymentTerms; }
        public void setOutstandingBalance(double outstandingBalance) { this.outstandingBalance = outstandingBalance; }
        public void setActive(boolean active) { this.active = active; }
    }
}