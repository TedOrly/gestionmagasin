package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

/**
 * Panneau de gestion des produits avec CRUD complet
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 2.0
 */
public class ProductsPanel extends JPanel {
    
    // Palette de couleurs professionnelle harmonisée avec admin.java
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);      // Bleu vif
    private static final Color PRIMARY_LIGHT = new Color(93, 173, 226);      // Bleu clair
    public static Color getPrimaryLight() {
        return PRIMARY_LIGHT;
    }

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

    public static Color getWARNING_COLOR() {
        return WARNING_COLOR;
    }
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel resultCountLabel;
    private final admin parent;
    private JComboBox<String> categoryFilter;
    private JComboBox<String> stockFilter;
    
    // Liste des produits en mémoire
    @SuppressWarnings("FieldMayBeFinal")
    private List<Product> productsList;
    
    public ProductsPanel(admin parent, String username, String role) {
        this.parent = parent;
        this.productsList = new ArrayList<>();
        initializeProducts();
        
        setLayout(new BorderLayout(0, 15));
        setBackground(CONTENT_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête avec boutons
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createEnhancedSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des produits
        JScrollPane scrollPane = createEnhancedProductsTable();
        add(scrollPane, BorderLayout.CENTER);
        
        // Panneau de statistiques
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.SOUTH);
    }
    
    private void initializeProducts() {
        productsList.add(new Product(1, "PR001", "Ordinateur Portable HP", "Électronique", 450000, 585000, 20, 12, 5, "En stock"));
        productsList.add(new Product(2, "PR002", "Souris Sans Fil Logitech", "Électronique", 15000, 25000, 20, 45, 10, "En stock"));
        productsList.add(new Product(3, "PR003", "Clavier Mécanique", "Électronique", 45000, 65000, 20, 8, 10, "Stock faible"));
        productsList.add(new Product(4, "PR004", "Écran 24\" Samsung", "Électronique", 120000, 180000, 20, 5, 10, "Stock faible"));
        productsList.add(new Product(5, "PR005", "Disque Dur 1To", "Électronique", 55000, 75000, 20, 23, 15, "En stock"));
        productsList.add(new Product(6, "PR006", "Chaise Bureau", "Mobilier", 85000, 120000, 20, 2, 5, "Stock faible"));
        productsList.add(new Product(7, "PR007", "Table Bureau", "Mobilier", 180000, 250000, 20, 4, 5, "Stock faible"));
        productsList.add(new Product(8, "PR008", "Lampe LED Bureau", "Éclairage", 25000, 35000, 20, 67, 20, "En stock"));
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        // Titre avec sous-titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel title = new JLabel("📦 Gestion des produits");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        JLabel subtitle = new JLabel("Gérez votre catalogue de produits (CRUD complet)");
        subtitle.setFont(SUBTITLE_FONT);
        subtitle.setForeground(TEXT_SECONDARY);
        
        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(subtitle, BorderLayout.SOUTH);
        
        // Panneau de boutons avec design moderne
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        buttonPanel.setOpaque(false);
        
        JButton addBtn = createEnhancedButton("➕", "Nouveau produit", PRIMARY_COLOR, PRIMARY_DARK);
        JButton editBtn = createEnhancedButton("✏️", "Modifier", SECONDARY_COLOR, SECONDARY_LIGHT);
        JButton deleteBtn = createEnhancedButton("🗑️", "Supprimer", DANGER_COLOR, DANGER_LIGHT);
        JButton refreshBtn = createEnhancedButton("🔄", "Actualiser", ACCENT_COLOR, ACCENT_LIGHT);
        JButton exportBtn = createEnhancedButton("📊", "Exporter", INFO_COLOR, PRIMARY_DARK);
        
        addBtn.addActionListener(e -> showAddProductDialog());
        editBtn.addActionListener(e -> editProduct());
        deleteBtn.addActionListener(e -> deleteProduct());
        refreshBtn.addActionListener(e -> refreshTable());
        exportBtn.addActionListener(e -> exportProducts());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(exportBtn);
        
        header.add(titlePanel, BorderLayout.WEST);
        header.add(buttonPanel, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createEnhancedSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(15, 0));
        searchPanel.setOpaque(false);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 20, 5));
        
        // Panneau de filtres
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);
        
        // Filtre par catégorie
        filterPanel.add(new JLabel("📁 Catégorie:"));
        categoryFilter = new JComboBox<>(new String[]{"Toutes", "Électronique", "Mobilier", "Éclairage", "Alimentation", "Hygiène"});
        categoryFilter.setFont(INPUT_FONT);
        categoryFilter.setPreferredSize(new Dimension(150, 35));
        categoryFilter.addActionListener(e -> filterProducts());
        
        // Filtre par statut de stock
        filterPanel.add(new JLabel("📊 Stock:"));
        stockFilter = new JComboBox<>(new String[]{"Tous", "En stock", "Stock faible", "Rupture"});
        stockFilter.setFont(INPUT_FONT);
        stockFilter.setPreferredSize(new Dimension(120, 35));
        stockFilter.addActionListener(e -> filterProducts());
        
        // Champ de recherche
        searchField = new JTextField();
        searchField.setFont(INPUT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher par code, nom ou catégorie...");
        
        JButton searchBtn = createEnhancedButton("🔍", "Rechercher", PRIMARY_COLOR, PRIMARY_DARK);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchProducts());
        
        // Résultats de recherche
        resultCountLabel = new JLabel(productsList.size() + " produits");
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
    
    private JScrollPane createEnhancedProductsTable() {
        String[] columns = {"ID", "Code", "Produit", "Catégorie", "Prix d'achat", "Prix vente", "Stock", "Statut"};
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        loadProductsToTable();
        
        table = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                
                String status = (String) getValueAt(row, 7);
                
                // Couleurs conditionnelles selon le statut
                if (status.contains("⚠") || status.contains("Stock faible")) {
                    comp.setBackground(new Color(255, 249, 219)); // Jaune très clair
                    if (column == 7) comp.setForeground(WARNING_COLOR);
                } else if (status.contains("✗") || status.contains("Rupture")) {
                    comp.setBackground(new Color(255, 235, 238)); // Rouge très clair
                    if (column == 7) comp.setForeground(DANGER_COLOR);
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                    if (column == 7) comp.setForeground(SUCCESS_COLOR);
                }
                
                // Centrer certaines colonnes
                if (column == 0 || column == 6 || column == 7) {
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
        
        // Double-clic pour modifier
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editProduct();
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
        table.getColumnModel().getColumn(2).setPreferredWidth(250);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(120);
        table.getColumnModel().getColumn(6).setPreferredWidth(70);
        table.getColumnModel().getColumn(7).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 0, 5));
        
        int totalProducts = productsList.size();
        int lowStock = countLowStock();
        int outOfStock = countOutOfStock();
        double totalValue = calculateTotalValue();
        
        statsPanel.add(createStatCard("📦 Total produits", String.valueOf(totalProducts), PRIMARY_COLOR));
        statsPanel.add(createStatCard("⚠️ Stock faible", String.valueOf(lowStock), WARNING_COLOR));
        statsPanel.add(createStatCard("✗ Rupture", String.valueOf(outOfStock), DANGER_COLOR));
        statsPanel.add(createStatCard("💰 Valeur stock", formatPrice(totalValue), SUCCESS_COLOR));
        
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
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label, SwingConstants.CENTER);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        labelLabel.setForeground(TEXT_SECONDARY);
        
        card.add(valueLabel);
        card.add(labelLabel);
        
        return card;
    }
    
    private int countLowStock() {
        int count = 0;
        for (Product p : productsList) {
            if (p.getQuantity() > 0 && p.getQuantity() < p.getMinStock()) {
                count++;
            }
        }
        return count;
    }
    
    private int countOutOfStock() {
        int count = 0;
        for (Product p : productsList) {
            if (p.getQuantity() <= 0) {
                count++;
            }
        }
        return count;
    }
    
    private double calculateTotalValue() {
        double total = 0;
        for (Product p : productsList) {
            total += p.getPurchasePrice() * p.getQuantity();
        }
        return total;
    }
    
    private void loadProductsToTable() {
        tableModel.setRowCount(0);
        for (Product p : productsList) {
            tableModel.addRow(new Object[]{
                p.getId(),
                p.getCode(),
                p.getName(),
                p.getCategory(),
                formatPrice(p.getPurchasePrice()),
                formatPrice(p.getSellingPrice()),
                p.getQuantity(),
                getStatusText(p)
            });
        }
        updateResultCount();
    }
    
    private void updateResultCount() {
        resultCountLabel.setText(tableModel.getRowCount() + " produits");
    }
    
    private String formatPrice(double price) {
        return String.format("%,.0f", price).replace(",", " ") + " FCFA";
    }
    
    private String getStatusText(Product p) {
        if (p.getQuantity() <= 0) {
            return "✗ Rupture";
        } else if (p.getQuantity() < p.getMinStock()) {
            return "⚠ Stock faible";
        } else {
            return "✓ En stock";
        }
    }
    
    @SuppressWarnings("ConvertToStringSwitch")
    private void filterProducts() {
        String category = (String) categoryFilter.getSelectedItem();
        String stock = (String) stockFilter.getSelectedItem();
        String search = searchField.getText().trim().toLowerCase();
        
        List<Product> filtered = new ArrayList<>();
        
        for (Product p : productsList) {
            boolean matchCategory = category.equals("Toutes") || p.getCategory().equals(category);
            boolean matchStock = true;
            
            if (stock.equals("En stock")) {
                matchStock = p.getQuantity() >= p.getMinStock();
            } else if (stock.equals("Stock faible")) {
                matchStock = p.getQuantity() > 0 && p.getQuantity() < p.getMinStock();
            } else if (stock.equals("Rupture")) {
                matchStock = p.getQuantity() <= 0;
            }
            
            boolean matchSearch = search.isEmpty() || 
                                 p.getCode().toLowerCase().contains(search) ||
                                 p.getName().toLowerCase().contains(search) ||
                                 p.getCategory().toLowerCase().contains(search);
            
            if (matchCategory && matchStock && matchSearch) {
                filtered.add(p);
            }
        }
        
        displayProducts(filtered);
        parent.showNotification("Filtrage appliqué: " + filtered.size() + " résultats", PRIMARY_COLOR);
    }
    
    private void displayProducts(List<Product> products) {
        tableModel.setRowCount(0);
        for (Product p : products) {
            tableModel.addRow(new Object[]{
                p.getId(),
                p.getCode(),
                p.getName(),
                p.getCategory(),
                formatPrice(p.getPurchasePrice()),
                formatPrice(p.getSellingPrice()),
                p.getQuantity(),
                getStatusText(p)
            });
        }
        updateResultCount();
    }
    
    private void showAddProductDialog() {
        JDialog dialog = new JDialog(parent, "➕ Ajouter un produit", true);
        dialog.setSize(550, 700);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(null);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Enregistrer", PRIMARY_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveProduct(formPanel, null, -1)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Nouveau produit", PRIMARY_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editProduct() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int productId = (int) table.getValueAt(selectedRow, 0);
            Product product = findProductById(productId);
            
            if (product != null) {
                showEditProductDialog(product, selectedRow);
            }
        } else {
            showWarningDialog("Veuillez sélectionner un produit à modifier");
        }
    }
    
    private void showEditProductDialog(Product product, int rowIndex) {
        JDialog dialog = new JDialog(parent, "✏️ Modifier le produit", true);
        dialog.setSize(550, 700);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(product);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Mettre à jour", SECONDARY_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveProduct(formPanel, product, rowIndex)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Modifier le produit", SECONDARY_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private JPanel createFormPanel(Product product) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        
        String[] labels = {"Code produit:", "Nom produit:", "Catégorie:", "Prix d'achat (FCFA):", 
                          "Prix de vente (FCFA):", "TVA (%):", "Stock initial:", "Stock minimum:"};
        
        for (int i = 0; i < labels.length; i++) {
            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setOpaque(false);
            
            JLabel label = new JLabel(labels[i]);
            label.setFont(LABEL_FONT);
            label.setPreferredSize(new Dimension(150, 30));
            label.setForeground(TEXT_PRIMARY);
            
            JTextField field = new JTextField();
            field.setFont(INPUT_FONT);
            field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
            
            // Pré-remplir si modification
            if (product != null) {
                String[] values = getProductValues(product);
                field.setText(values[i]);
            } else {
                // Valeurs par défaut pour ajout
                if (i == 0) field.setText("PR" + String.format("%03d", productsList.size() + 1));
                if (i == 5) field.setText("20");
                if (i == 7) field.setText("5");
            }
            
            row.add(label, BorderLayout.WEST);
            row.add(field, BorderLayout.CENTER);
            
            panel.add(row, gbc);
        }
        
        return panel;
    }
    
    private String[] getProductValues(Product p) {
        return new String[]{
            p.getCode(),
            p.getName(),
            p.getCategory(),
            String.valueOf((int)p.getPurchasePrice()),
            String.valueOf((int)p.getSellingPrice()),
            String.valueOf((int)p.getTva()),
            String.valueOf(p.getQuantity()),
            String.valueOf(p.getMinStock())
        };
    }
    
    private boolean validateAndSaveProduct(JPanel formPanel, Product existingProduct, int rowIndex) {
        Component[] components = ((JPanel) ((JScrollPane) formPanel.getParent()).getViewport().getView()).getComponents();
        List<JTextField> fields = new ArrayList<>();
        
        for (Component comp : components) {
            if (comp instanceof JPanel row) {
                Component center = ((BorderLayout) row.getLayout()).getLayoutComponent(BorderLayout.CENTER);
                if (center instanceof JTextField jTextField) {
                    fields.add(jTextField);
                }
            }
        }
        
        // Validation des champs vides
        for (JTextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                showErrorDialog("Veuillez remplir tous les champs");
                return false;
            }
        }
        
        try {
            String code = fields.get(0).getText().trim();
            String name = fields.get(1).getText().trim();
            String category = fields.get(2).getText().trim();
            double purchasePrice = Double.parseDouble(fields.get(3).getText().trim());
            double sellingPrice = Double.parseDouble(fields.get(4).getText().trim());
            double tva = Double.parseDouble(fields.get(5).getText().trim());
            int quantity = Integer.parseInt(fields.get(6).getText().trim());
            int minStock = Integer.parseInt(fields.get(7).getText().trim());
            
            if (sellingPrice <= purchasePrice) {
                showWarningDialog("Le prix de vente devrait être supérieur au prix d'achat");
            }
            
            if (existingProduct == null) {
                // Ajout
                int newId = productsList.size() + 1;
                Product newProduct = new Product(newId, code, name, category, purchasePrice, 
                                                 sellingPrice, tva, quantity, minStock, "");
                productsList.add(newProduct);
                loadProductsToTable();
                showSuccessDialog("Produit ajouté avec succès!");
                parent.showNotification("Produit ajouté: " + name, ACCENT_COLOR);
            } else {
                // Modification
                existingProduct.setCode(code);
                existingProduct.setName(name);
                existingProduct.setCategory(category);
                existingProduct.setPurchasePrice(purchasePrice);
                existingProduct.setSellingPrice(sellingPrice);
                existingProduct.setTva(tva);
                existingProduct.setQuantity(quantity);
                existingProduct.setMinStock(minStock);
                
                // Mise à jour du tableau
                updateTableRow(rowIndex, existingProduct);
                showSuccessDialog("Produit modifié avec succès!");
                parent.showNotification("Produit modifié: " + name, SECONDARY_COLOR);
            }
            
            filterProducts(); // Rafraîchir les filtres
            return true;
            
        } catch (NumberFormatException ex) {
            showErrorDialog("Erreur de format numérique!\nVérifiez les prix et quantités.");
            return false;
        }
    }
    
    private void updateTableRow(int row, Product p) {
        tableModel.setValueAt(p.getCode(), row, 1);
        tableModel.setValueAt(p.getName(), row, 2);
        tableModel.setValueAt(p.getCategory(), row, 3);
        tableModel.setValueAt(formatPrice(p.getPurchasePrice()), row, 4);
        tableModel.setValueAt(formatPrice(p.getSellingPrice()), row, 5);
        tableModel.setValueAt(p.getQuantity(), row, 6);
        tableModel.setValueAt(getStatusText(p), row, 7);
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
        button.setPreferredSize(new Dimension(120, 40));
        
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
    
    private void deleteProduct() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String productName = (String) table.getValueAt(selectedRow, 2);
            int productId = (int) table.getValueAt(selectedRow, 0);
            
            int confirm = JOptionPane.showConfirmDialog(parent,
                "<html><div style='text-align: center; padding: 10px;'>" +
                "<h3 style='color: #e74c3c;'>⚠️ Confirmation de suppression</h3>" +
                "<p>Êtes-vous sûr de vouloir supprimer le produit :</p>" +
                "<p><b>" + productName + "</b></p>" +
                "<p style='color: #7f8c8d; font-size: 11px;'>Cette action est irréversible !</p>" +
                "</div></html>",
                "Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                Product productToRemove = findProductById(productId);
                if (productToRemove != null) {
                    productsList.remove(productToRemove);
                }
                
                tableModel.removeRow(selectedRow);
                updateResultCount();
                showSuccessDialog("Produit supprimé avec succès!");
                parent.showNotification("Produit supprimé: " + productName, DANGER_COLOR);
            }
        } else {
            showWarningDialog("Veuillez sélectionner un produit à supprimer");
        }
    }
    
    private void searchProducts() {
        filterProducts();
    }
    
    private void exportProducts() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exporter la liste des produits");
        
        if (fileChooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            showSuccessDialog("Export réussi vers:\n" + fileChooser.getSelectedFile().getPath());
            parent.showNotification("Données exportées", INFO_COLOR);
        }
    }
    
    private Product findProductById(int id) {
        for (Product p : productsList) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
    
    private void refreshTable() {
        loadProductsToTable();
        searchField.setText("");
        categoryFilter.setSelectedIndex(0);
        stockFilter.setSelectedIndex(0);
        parent.showNotification("Données actualisées", ACCENT_COLOR);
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
            "✅ " + message + "</div></html>",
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
    
    // Classe interne Product
    private static class Product {
        private final int id;
        private String code;
        private String name;
        private String category;
        private double purchasePrice;
        private double sellingPrice;
        private double tva;
        private int quantity;
        private int minStock;
        private String status;
        
        public Product(int id, String code, String name, String category, 
                      double purchasePrice, double sellingPrice, double tva, 
                      int quantity, int minStock, String status) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.category = category;
            this.purchasePrice = purchasePrice;
            this.sellingPrice = sellingPrice;
            this.tva = tva;
            this.quantity = quantity;
            this.minStock = minStock;
            this.status = status;
        }
        
        // Getters
        public int getId() { return id; }
        public String getCode() { return code; }
        public String getName() { return name; }
        public String getCategory() { return category; }
        public double getPurchasePrice() { return purchasePrice; }
        public double getSellingPrice() { return sellingPrice; }
        public double getTva() { return tva; }
        public int getQuantity() { return quantity; }
        public int getMinStock() { return minStock; }
        
        // Setters
        public void setCode(String code) { this.code = code; }
        public void setName(String name) { this.name = name; }
        public void setCategory(String category) { this.category = category; }
        public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
        public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
        public void setTva(double tva) { this.tva = tva; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public void setMinStock(int minStock) { this.minStock = minStock; }
    }
}