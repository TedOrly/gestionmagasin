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

/**
 * Panneau de gestion des ventes avec caisse interactive
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 2.0
 */
public class SalesPanel extends JPanel {
    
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
    private static final Font TOTAL_FONT = new Font("Segoe UI", Font.BOLD, 24);

    public static Color getSECONDARY_COLOR() {
        return SECONDARY_COLOR;
    }
    
    private JTable productsTable;
    private DefaultTableModel productsTableModel;
    private JTable cartTable;
    private DefaultTableModel cartTableModel;
    private JLabel totalLabel;
    private JLabel subtotalLabel;
    private JLabel taxLabel;
    private JLabel discountLabel;
    private JTextField barcodeField;
    private JTextField searchField;
    private JLabel resultCountLabel;
    private JComboBox<String> customerCombo;
    private JTextField discountField;
    private final admin parent;
    
    private double subtotal = 0;
    private double tax = 0;
    private double discount = 0;
    private double total = 0;
    private static final double TAX_RATE = 0.20; // 20% TVA
    
    // Liste des produits en vente
    private List<Product> productCatalog;
    
    public SalesPanel(admin parent, String username, String role) {
        this.parent = parent;
        this.productCatalog = new ArrayList<>();
        initializeProductCatalog();
        
        setLayout(new BorderLayout(10, 10));
        setBackground(CONTENT_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panneau principal divisé en deux
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(700);
        splitPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        splitPane.setBackground(CONTENT_BACKGROUND);
        
        // Panneau gauche - Liste des produits et recherche
        JPanel leftPanel = createLeftPanel();
        splitPane.setLeftComponent(leftPanel);
        
        // Panneau droit - Panier et caisse
        JPanel rightPanel = createRightPanel();
        splitPane.setRightComponent(rightPanel);
        
        add(splitPane, BorderLayout.CENTER);
    }
    
    private void initializeProductCatalog() {
        productCatalog.add(new Product(1, "PR001", "Ordinateur Portable HP", 585000, 12, "Électronique"));
        productCatalog.add(new Product(2, "PR002", "Souris Sans Fil Logitech", 25000, 45, "Électronique"));
        productCatalog.add(new Product(3, "PR003", "Clavier Mécanique", 65000, 8, "Électronique"));
        productCatalog.add(new Product(4, "PR004", "Écran 24\" Samsung", 180000, 5, "Électronique"));
        productCatalog.add(new Product(5, "PR005", "Disque Dur 1To", 75000, 23, "Électronique"));
        productCatalog.add(new Product(6, "PR006", "Chaise Bureau", 120000, 2, "Mobilier"));
        productCatalog.add(new Product(7, "PR007", "Table Bureau", 250000, 4, "Mobilier"));
        productCatalog.add(new Product(8, "PR008", "Lampe LED Bureau", 35000, 67, "Éclairage"));
        productCatalog.add(new Product(9, "PR009", "Café en Grain 1kg", 8500, 120, "Alimentation"));
        productCatalog.add(new Product(10, "PR010", "Eau Minérale 6x1L", 4500, 200, "Alimentation"));
    }
    
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // En-tête avec statistiques
        JPanel headerPanel = createLeftHeader();
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Barre de recherche avancée
        JPanel searchPanel = createEnhancedSearchPanel();
        panel.add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des produits
        JScrollPane scrollPane = createProductsTable();
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Panier rapide et actions
        JPanel actionPanel = createLeftActionPanel();
        panel.add(actionPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createLeftHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JLabel title = new JLabel("📦 Catalogue produits");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        // Statistiques rapides
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        statsPanel.setOpaque(false);
        
        int totalProducts = productCatalog.size();
        int inStock = countInStock();
        
        statsPanel.add(createStatChip("📊 Total", String.valueOf(totalProducts), PRIMARY_COLOR));
        statsPanel.add(createStatChip("✅ En stock", String.valueOf(inStock), SUCCESS_COLOR));
        
        panel.add(title, BorderLayout.WEST);
        panel.add(statsPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createStatChip(String label, String value, Color color) {
        JPanel chip = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 2));
        chip.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 20));
        chip.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 1, true),
            BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        valueLabel.setForeground(color);
        
        JLabel labelLabel = new JLabel(label);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        labelLabel.setForeground(TEXT_SECONDARY);
        
        chip.add(valueLabel);
        chip.add(labelLabel);
        
        return chip;
    }
    
    private int countInStock() {
        int count = 0;
        for (Product p : productCatalog) {
            if (p.getStock() > 0) count++;
        }
        return count;
    }
    
    private JPanel createEnhancedSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Filtres rapides
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        filterPanel.setOpaque(false);
        
        String[] categories = {"Toutes", "Électronique", "Mobilier", "Éclairage", "Alimentation"};
        JComboBox<String> categoryFilter = new JComboBox<>(categories);
        categoryFilter.setFont(INPUT_FONT);
        categoryFilter.setPreferredSize(new Dimension(120, 35));
        categoryFilter.addActionListener(e -> filterByCategory((String) categoryFilter.getSelectedItem()));
        
        filterPanel.add(new JLabel("📁 Catégorie:"));
        filterPanel.add(categoryFilter);
        
        // Champ de recherche
        searchField = new JTextField();
        searchField.setFont(INPUT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher un produit (code, nom)...");
        
        JButton searchBtn = createEnhancedButton("🔍", "Rechercher", PRIMARY_COLOR, PRIMARY_DARK);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchProducts());
        
        // Résultats
        resultCountLabel = new JLabel(productCatalog.size() + " produits");
        resultCountLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        resultCountLabel.setForeground(TEXT_SECONDARY);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        rightPanel.setOpaque(false);
        rightPanel.add(resultCountLabel);
        rightPanel.add(searchBtn);
        
        panel.add(filterPanel, BorderLayout.WEST);
        panel.add(searchField, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JScrollPane createProductsTable() {
        String[] columns = {"ID", "Code", "Produit", "Catégorie", "Prix", "Stock"};
        
        productsTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        loadProductsToTable(productCatalog);
        
        productsTable = new JTable(productsTableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                
                int stock = (int) getValueAt(row, 5);
                
                // Couleur selon le stock
                if (stock <= 0) {
                    comp.setBackground(new Color(255, 235, 238)); // Rouge clair
                    if (column == 5) comp.setForeground(DANGER_COLOR);
                } else if (stock < 5) {
                    comp.setBackground(new Color(255, 249, 219)); // Jaune clair
                    if (column == 5) comp.setForeground(WARNING_COLOR);
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                    if (column == 5) comp.setForeground(SUCCESS_COLOR);
                }
                
                // Centrer certaines colonnes
                if (column == 0 || column == 4 || column == 5) {
                    ((JLabel) comp).setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    ((JLabel) comp).setHorizontalAlignment(SwingConstants.LEFT);
                }
                
                return comp;
            }
        };
        
        productsTable.setFont(TABLE_FONT);
        productsTable.setRowHeight(40);
        productsTable.setShowGrid(false);
        productsTable.setIntercellSpacing(new Dimension(0, 0));
        productsTable.setSelectionBackground(new Color(232, 242, 254));
        productsTable.setSelectionForeground(TEXT_PRIMARY);
        productsTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Double-clic pour ajouter au panier
        productsTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    addToCart();
                }
            }
        });
        
        // Personnalisation de l'en-tête
        JTableHeader header = productsTable.getTableHeader();
        header.setFont(TABLE_HEADER_FONT);
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(100, 45));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        // Définir les largeurs de colonnes
        productsTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        productsTable.getColumnModel().getColumn(1).setPreferredWidth(80);
        productsTable.getColumnModel().getColumn(2).setPreferredWidth(250);
        productsTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        productsTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        productsTable.getColumnModel().getColumn(5).setPreferredWidth(70);
        
        JScrollPane scrollPane = new JScrollPane(productsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private void loadProductsToTable(List<Product> products) {
        productsTableModel.setRowCount(0);
        for (Product p : products) {
            productsTableModel.addRow(new Object[]{
                p.getId(),
                p.getCode(),
                p.getName(),
                p.getCategory(),
                formatPrice(p.getPrice()),
                p.getStock()
            });
        }
        resultCountLabel.setText(products.size() + " produits");
    }
    
    private JPanel createLeftActionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JButton addToCartBtn = createEnhancedButton("➕", "Ajouter au panier", ACCENT_COLOR, ACCENT_LIGHT);
        addToCartBtn.setPreferredSize(new Dimension(200, 45));
        addToCartBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addToCartBtn.addActionListener(e -> addToCart());
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(addToCartBtn);
        
        panel.add(btnPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // En-tête du panier
        JPanel headerPanel = createRightHeader();
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Scan code-barres
        JPanel scanPanel = createBarcodePanel();
        panel.add(scanPanel, BorderLayout.NORTH);
        
        // Sélection client
        JPanel customerPanel = createCustomerPanel();
        panel.add(customerPanel, BorderLayout.NORTH);
        
        // Tableau du panier
        JScrollPane cartScroll = createCartTable();
        panel.add(cartScroll, BorderLayout.CENTER);
        
        // Totaux et remise
        JPanel totalsPanel = createTotalsPanel();
        panel.add(totalsPanel, BorderLayout.SOUTH);
        
        // Boutons de paiement
        JPanel paymentPanel = createPaymentPanel();
        panel.add(paymentPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createRightHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JLabel title = new JLabel("🧾 Panier / Caisse");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        JLabel saleNumber = new JLabel("Vente #" + generateSaleNumber());
        saleNumber.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saleNumber.setForeground(TEXT_SECONDARY);
        saleNumber.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(title, BorderLayout.WEST);
        panel.add(saleNumber, BorderLayout.EAST);
        
        return panel;
    }
    
    private String generateSaleNumber() {
        return "V" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
    
    private JPanel createBarcodePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Icône de scan
        JLabel scanIcon = new JLabel("📷");
        scanIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        scanIcon.setForeground(PRIMARY_COLOR);
        
        barcodeField = new JTextField();
        barcodeField.setFont(INPUT_FONT);
        barcodeField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        barcodeField.putClientProperty("JTextField.placeholderText", "Scanner un code-barres...");
        
        JButton addBtn = createEnhancedButton("➕", "Ajouter", PRIMARY_COLOR, PRIMARY_DARK);
        addBtn.setPreferredSize(new Dimension(100, 38));
        addBtn.addActionListener(e -> addByBarcode());
        
        barcodeField.addActionListener(e -> addByBarcode());
        
        panel.add(scanIcon, BorderLayout.WEST);
        panel.add(barcodeField, BorderLayout.CENTER);
        panel.add(addBtn, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JLabel customerLabel = new JLabel("👤 Client:");
        customerLabel.setFont(LABEL_FONT);
        customerLabel.setForeground(TEXT_PRIMARY);
        
        customerCombo = new JComboBox<>(new String[]{
            "Client anonyme",
            "Dupont Jean (⭐ 150 pts)",
            "Martin Sophie (⭐ 75 pts)",
            "Bernard Pierre (⭐ 200 pts)",
            "Moreau Julie (⭐ 320 pts)"
        });
        customerCombo.setFont(INPUT_FONT);
        customerCombo.setPreferredSize(new Dimension(200, 35));
        
        JButton newCustomerBtn = createSmallButton("➕", "Nouveau", PRIMARY_COLOR);
        newCustomerBtn.addActionListener(e -> showNewCustomerDialog());
        
        panel.add(customerLabel, BorderLayout.WEST);
        panel.add(customerCombo, BorderLayout.CENTER);
        panel.add(newCustomerBtn, BorderLayout.EAST);
        
        return panel;
    }
    
    private JScrollPane createCartTable() {
        String[] cartColumns = {"Produit", "Prix unitaire", "Quantité", "Total", ""};
        cartTableModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; // Seule la quantité est éditable
            }
        };
        
        cartTable = new JTable(cartTableModel);
        cartTable.setFont(TABLE_FONT);
        cartTable.setRowHeight(40);
        cartTable.setShowGrid(false);
        cartTable.setIntercellSpacing(new Dimension(0, 0));
        
        // Éditeur de quantité personnalisé
        cartTable.getColumnModel().getColumn(2).setCellEditor(new SpinnerEditor());
        
        // Bouton de suppression
        cartTable.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        cartTable.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox()));
        
        // Mettre à jour le total quand la quantité change
        cartTable.getModel().addTableModelListener(e -> {
            if (e.getColumn() == 2 || e.getColumn() == 4) {
                calculateTotals();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(cartTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        return scrollPane;
    }
    
    private JPanel createTotalsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_LIGHT),
            BorderFactory.createEmptyBorder(15, 5, 15, 5)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 5, 3, 5);
        
        // Remise
        JPanel discountRow = new JPanel(new BorderLayout(10, 0));
        discountRow.setOpaque(false);
        
        JLabel discountLabel = new JLabel("💰 Remise (%):");
        discountLabel.setFont(LABEL_FONT);
        discountLabel.setForeground(TEXT_PRIMARY);
        
        discountField = new JTextField("0");
        discountField.setFont(INPUT_FONT);
        discountField.setPreferredSize(new Dimension(80, 30));
        discountField.setHorizontalAlignment(SwingConstants.RIGHT);
        discountField.addActionListener(e -> applyDiscount());
        discountField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                applyDiscount();
            }
        });
        
        discountRow.add(discountLabel, BorderLayout.WEST);
        discountRow.add(discountField, BorderLayout.EAST);
        panel.add(discountRow, gbc);
        
        // Sous-total
        JPanel subtotalRow = createTotalRow("Sous-total:", "0 FCFA");
        subtotalLabel = (JLabel) subtotalRow.getComponent(1);
        panel.add(subtotalRow, gbc);
        
        // TVA
        JPanel taxRow = createTotalRow("TVA (20%):", "0 FCFA");
        taxLabel = (JLabel) taxRow.getComponent(1);
        panel.add(taxRow, gbc);
        
        // Ligne de séparation
        JSeparator separator = new JSeparator();
        separator.setForeground(BORDER_DARK);
        panel.add(separator, gbc);
        
        // Total
        JPanel totalRow = createTotalRow("TOTAL:", "0 FCFA");
        totalLabel = (JLabel) totalRow.getComponent(1);
        totalLabel.setFont(TOTAL_FONT);
        totalLabel.setForeground(PRIMARY_COLOR);
        panel.add(totalRow, gbc);
        
        return panel;
    }
    
    private JPanel createTotalRow(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(LABEL_FONT);
        labelComp.setForeground(TEXT_PRIMARY);
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        valueComp.setForeground(TEXT_PRIMARY);
        valueComp.setHorizontalAlignment(SwingConstants.RIGHT);
        
        panel.add(labelComp, BorderLayout.WEST);
        panel.add(valueComp, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JButton cashBtn = createPaymentButton("💵 Espèces", ACCENT_COLOR);
        JButton cardBtn = createPaymentButton("💳 Carte", PRIMARY_COLOR);
        JButton mobileBtn = createPaymentButton("📱 Mobile Money", WARNING_COLOR);
        JButton clearBtn = createPaymentButton("🗑️ Vider", DANGER_COLOR);
        
        cashBtn.addActionListener(e -> processPayment("ESPECES"));
        cardBtn.addActionListener(e -> processPayment("CARTE"));
        mobileBtn.addActionListener(e -> processPayment("MOBILE_MONEY"));
        clearBtn.addActionListener(e -> clearCart());
        
        panel.add(cashBtn);
        panel.add(cardBtn);
        panel.add(mobileBtn);
        panel.add(clearBtn);
        
        return panel;
    }
    
    private JButton createPaymentButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(TEXT_WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 50));
        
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
    
    private void addToCart() {
        int selectedRow = productsTable.getSelectedRow();
        if (selectedRow >= 0) {
            String productName = (String) productsTable.getValueAt(selectedRow, 2);
            String priceStr = (String) productsTable.getValueAt(selectedRow, 4);
            int stock = (int) productsTable.getValueAt(selectedRow, 5);
            String code = (String) productsTable.getValueAt(selectedRow, 1);
            
            if (stock > 0) {
                double price = parsePrice(priceStr);
                
                // Vérifier si le produit est déjà dans le panier
                boolean found = false;
                for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                    if (cartTableModel.getValueAt(i, 0).equals(productName)) {
                        int qty = (int) cartTableModel.getValueAt(i, 2);
                        cartTableModel.setValueAt(qty + 1, i, 2);
                        found = true;
                        break;
                    }
                }
                
                if (!found) {
                    cartTableModel.addRow(new Object[]{
                        productName, 
                        formatPrice(price), 
                        1, 
                        formatPrice(price),
                        "🗑️"
                    });
                }
                
                // Mettre à jour le stock dans le catalogue
                updateProductStock(code, stock - 1);
                
                calculateTotals();
                parent.showNotification("✅ " + productName + " ajouté au panier", ACCENT_COLOR);
            } else {
                showErrorDialog("Stock insuffisant pour ce produit");
            }
        } else {
            showWarningDialog("Veuillez sélectionner un produit");
        }
    }
    
    private void updateProductStock(String code, int newStock) {
        for (int i = 0; i < productsTableModel.getRowCount(); i++) {
            if (productsTableModel.getValueAt(i, 1).equals(code)) {
                productsTableModel.setValueAt(newStock, i, 5);
                break;
            }
        }
    }
    
    private void addByBarcode() {
        String barcode = barcodeField.getText().trim();
        if (!barcode.isEmpty()) {
            for (int i = 0; i < productsTableModel.getRowCount(); i++) {
                if (productsTableModel.getValueAt(i, 1).equals(barcode)) {
                    productsTable.setRowSelectionInterval(i, i);
                    addToCart();
                    barcodeField.setText("");
                    return;
                }
            }
            showErrorDialog("Produit non trouvé: " + barcode);
        }
    }
    
    private double parsePrice(String priceStr) {
        return Double.parseDouble(priceStr.replace(" FCFA", "").replace(" ", ""));
    }
    
    private void applyDiscount() {
        try {
            discount = Double.parseDouble(discountField.getText().trim());
            if (discount < 0 || discount > 100) {
                discount = 0;
                discountField.setText("0");
                showWarningDialog("La remise doit être entre 0 et 100%");
            }
            calculateTotals();
        } catch (NumberFormatException e) {
            discount = 0;
            discountField.setText("0");
        }
    }
    
    private void calculateTotals() {
        subtotal = 0;
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            String priceStr = cartTableModel.getValueAt(i, 1).toString();
            int qty = (int) cartTableModel.getValueAt(i, 2);
            double price = parsePrice(priceStr);
            double lineTotal = price * qty;
            cartTableModel.setValueAt(formatPrice(lineTotal), i, 3);
            subtotal += lineTotal;
        }
        
        double discountAmount = subtotal * (discount / 100);
        double subtotalAfterDiscount = subtotal - discountAmount;
        tax = subtotalAfterDiscount * TAX_RATE;
        total = subtotalAfterDiscount + tax;
        
        subtotalLabel.setText(formatPrice(subtotal));
        taxLabel.setText(formatPrice(tax));
        totalLabel.setText(formatPrice(total));
    }
    
    private String formatPrice(double price) {
        return String.format("%,.0f FCFA", price).replace(",", " ");
    }
    
    private void processPayment(String method) {
        if (cartTableModel.getRowCount() == 0) {
            showErrorDialog("Le panier est vide");
            return;
        }
        
        String customer = (String) customerCombo.getSelectedItem();
        int pointsEarned = (int) (total / 1000); // 1 point par 1000 FCFA
        
        String message = String.format("""
            <html><div style='padding: 15px; font-family: Segoe UI;'>
                <h2 style='color: #2c3e50; text-align: center;'>🧾 FACTURE</h2>
                
                <table style='width: 100%%; margin: 10px 0;'>
                    <tr><td><b>Date:</b></td><td>%s</td></tr>
                    <tr><td><b>Client:</b></td><td>%s</td></tr>
                    <tr><td><b>Paiement:</b></td><td>%s</td></tr>
                </table>
                
                <hr style='border: 1px solid #ecf0f1;'>
                
                <table style='width: 100%%;'>
                    <tr>
                        <td><b>Sous-total:</b></td>
                        <td align='right'>%s</td>
                    </tr>
                    <tr>
                        <td><b>Remise (%.0f%%):</b></td>
                        <td align='right'>- %s</td>
                    </tr>
                    <tr>
                        <td><b>TVA (20%%):</b></td>
                        <td align='right'>%s</td>
                    </tr>
                    <tr>
                        <td><h3>TOTAL:</h3></td>
                        <td align='right'><h3 style='color: #3498db;'>%s</h3></td>
                    </tr>
                </table>
                
                <hr style='border: 1px solid #ecf0f1;'>
                
                <p style='text-align: center; color: #27ae60;'>⭐ Points gagnés: %d</p>
                <p style='text-align: center; font-size: 11px; color: #7f8c8d;'>
                    Merci de votre confiance !
                </p>
            </div></html>
            """,
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
            customer,
            getPaymentMethodName(method),
            subtotalLabel.getText(),
            discount,
            formatPrice(subtotal * discount / 100),
            taxLabel.getText(),
            totalLabel.getText(),
            pointsEarned
        );
        
        int confirm = JOptionPane.showConfirmDialog(parent, message, 
            "Confirmation de paiement", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String transactionNumber = "TRX" + System.currentTimeMillis();
            
            JOptionPane.showMessageDialog(parent,
                "<html><div style='text-align: center; padding: 10px;'>" +
                "<h3 style='color: #27ae60;'>✅ Vente enregistrée</h3>" +
                "<p>Transaction: " + transactionNumber + "</p>" +
                "<p style='color: #f39c12;'>⭐ Points fidélité: " + pointsEarned + "</p>" +
                "</div></html>",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE);
            
            clearCart();
            parent.showNotification("Vente enregistrée - " + formatPrice(total), ACCENT_COLOR);
        }
    }
    
    private String getPaymentMethodName(String method) {
        switch (method) {
            case "ESPECES": return "💵 Espèces";
            case "CARTE": return "💳 Carte bancaire";
            case "MOBILE_MONEY": return "📱 Mobile Money";
            default: return method;
        }
    }
    
    private void clearCart() {
        cartTableModel.setRowCount(0);
        subtotal = 0;
        tax = 0;
        discount = 0;
        total = 0;
        discountField.setText("0");
        subtotalLabel.setText("0 FCFA");
        taxLabel.setText("0 FCFA");
        totalLabel.setText("0 FCFA");
        barcodeField.setText("");
        loadProductsToTable(productCatalog); // Recharger les stocks
    }
    
    private void searchProducts() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        if (!searchTerm.isEmpty()) {
            List<Product> results = new ArrayList<>();
            for (Product p : productCatalog) {
                if (p.getCode().toLowerCase().contains(searchTerm) ||
                    p.getName().toLowerCase().contains(searchTerm) ||
                    p.getCategory().toLowerCase().contains(searchTerm)) {
                    results.add(p);
                }
            }
            
            loadProductsToTable(results);
            
            if (results.isEmpty()) {
                parent.showNotification("Aucun produit trouvé", WARNING_COLOR);
            } else {
                parent.showNotification(results.size() + " produit(s) trouvé(s)", PRIMARY_COLOR);
            }
        } else {
            loadProductsToTable(productCatalog);
        }
    }
    
    private void filterByCategory(String category) {
        if (category.equals("Toutes")) {
            loadProductsToTable(productCatalog);
        } else {
            List<Product> filtered = new ArrayList<>();
            for (Product p : productCatalog) {
                if (p.getCategory().equals(category)) {
                    filtered.add(p);
                }
            }
            loadProductsToTable(filtered);
        }
    }
    
    private void showNewCustomerDialog() {
        JOptionPane.showMessageDialog(parent,
            "<html><div style='text-align: center; padding: 10px;'>" +
            "<h3 style='color: #3498db;'>➕ Nouveau client</h3>" +
            "<p>Formulaire d'ajout de client en cours de développement</p>" +
            "</div></html>",
            "Nouveau client",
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
    
    private JButton createSmallButton(String icon, String text, Color bgColor) {
        JButton button = new JButton(icon + " " + text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        button.setForeground(TEXT_WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(80, 30));
        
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
    
    // Classe interne Product
    private static class Product {
        private int id;
        private String code;
        private String name;
        private double price;
        private int stock;
        private String category;
        
        public Product(int id, String code, String name, double price, int stock, String category) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.category = category;
        }
        
        public int getId() { return id; }
        public String getCode() { return code; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getStock() { return stock; }
        public String getCategory() { return category; }
    }
    
    // Renderer pour les boutons dans le tableau
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setBackground(DANGER_COLOR);
            setForeground(Color.WHITE);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(new Font("Segoe UI", Font.BOLD, 11));
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            setText("🗑️ Supprimer");
            return this;
        }
    }
    
    // Editor pour les boutons dans le tableau
    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        
        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.setBackground(DANGER_COLOR);
            button.setForeground(Color.WHITE);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setFont(new Font("Segoe UI", Font.BOLD, 11));
            
            button.addActionListener(e -> fireEditingStopped());
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = "🗑️ Supprimer";
            button.setText(label);
            isPushed = true;
            return button;
        }
        
        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                int row = cartTable.getSelectedRow();
                if (row >= 0) {
                    cartTableModel.removeRow(row);
                }
            }
            isPushed = false;
            return label;
        }
        
        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }
    
    // Editor pour les quantités avec spinner
    class SpinnerEditor extends DefaultCellEditor {
        JSpinner spinner;
        JSpinner.NumberEditor editor;
        JTextField textField;
        boolean isPaused;
        
        public SpinnerEditor() {
            super(new JTextField());
            spinner = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
            editor = new JSpinner.NumberEditor(spinner);
            spinner.setEditor(editor);
            spinner.setFont(INPUT_FONT);
            
            textField = editor.getTextField();
            textField.setHorizontalAlignment(SwingConstants.CENTER);
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            spinner.setValue(value);
            return spinner;
        }
        
        @Override
        public Object getCellEditorValue() {
            return spinner.getValue();
        }
    }
}