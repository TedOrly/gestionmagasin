package view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

/**
 * Panneau de gestion des catégories avec CRUD complet
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 2.1
 */
public class CategoriesPanel extends JPanel {
    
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
    private JLabel totalCategoriesLabel;
    private JLabel activeCategoriesLabel;
    private JLabel subCategoriesLabel;
    private JComboBox<String> statusFilter;
    private admin parent;
    
    // Liste des catégories en mémoire
    @SuppressWarnings("FieldMayBeFinal")
    private List<Category> categoriesList;
    
    public CategoriesPanel(admin parent, String username, String role) {
        this.parent = parent;
        this.categoriesList = new ArrayList<>();
        initializeCategories();
        
        setLayout(new BorderLayout(0, 15));
        setBackground(CONTENT_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Initialiser les labels
        totalCategoriesLabel = new JLabel("0");
        activeCategoriesLabel = new JLabel("0");
        subCategoriesLabel = new JLabel("0");
        
        // En-tête avec boutons
        JPanel header = createEnhancedHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createEnhancedSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des catégories
        JScrollPane scrollPane = createEnhancedCategoriesTable();
        add(scrollPane, BorderLayout.CENTER);
        
        // Panneau de statistiques
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.SOUTH);
        
        // Charger les données
        loadCategoriesToTable();
    }
    
    private void initializeCategories() {
        categoriesList.add(new Category(1, "CAT001", "Électronique", "Produits électroniques", null, true));
        categoriesList.add(new Category(2, "CAT002", "Mobilier", "Meubles de bureau", null, true));
        categoriesList.add(new Category(3, "CAT003", "Éclairage", "Lampes et éclairage", null, true));
        categoriesList.add(new Category(4, "CAT004", "Alimentation", "Produits alimentaires", null, true));
        categoriesList.add(new Category(5, "CAT005", "Hygiène", "Produits d'hygiène", null, true));
        categoriesList.add(new Category(6, "CAT006", "Ordinateurs", "Ordinateurs portables", "Électronique", true));
        categoriesList.add(new Category(7, "CAT007", "Périphériques", "Souris, claviers", "Électronique", true));
        categoriesList.add(new Category(8, "CAT008", "Tables", "Tables de bureau", "Mobilier", true));
        categoriesList.add(new Category(9, "CAT009", "Chaises", "Chaises de bureau", "Mobilier", true));
        categoriesList.add(new Category(10, "CAT010", "LED", "Lampes LED", "Éclairage", false));
    }
    
    private JPanel createEnhancedHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        // Titre avec sous-titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel title = new JLabel("🏷️ Gestion des catégories");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        JLabel subtitle = new JLabel("Organisez vos produits par catégories et sous-catégories");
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
        JButton refreshBtn = createEnhancedButton("🔄", "Actualiser", ACCENT_COLOR, ACCENT_LIGHT);
        JButton treeBtn = createEnhancedButton("🌲", "Arborescence", INFO_COLOR, PRIMARY_DARK);
        
        addBtn.addActionListener(e -> showAddCategoryDialog());
        editBtn.addActionListener(e -> editCategory());
        deleteBtn.addActionListener(e -> deleteCategory());
        refreshBtn.addActionListener(e -> refreshTable());
        treeBtn.addActionListener(e -> showCategoryTree());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(treeBtn);
        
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
        statusFilter = new JComboBox<>(new String[]{"Toutes", "Actives", "Inactives"});
        statusFilter.setFont(INPUT_FONT);
        statusFilter.setPreferredSize(new Dimension(120, 35));
        statusFilter.addActionListener(e -> filterCategories());
        
        // Champ de recherche
        searchField = new JTextField();
        searchField.setFont(INPUT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher par code, nom ou description...");
        
        JButton searchBtn = createEnhancedButton("🔍", "Rechercher", PRIMARY_COLOR, PRIMARY_DARK);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchCategories());
        
        // Résultats de recherche
        resultCountLabel = new JLabel(categoriesList.size() + " catégories");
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
    
    private JScrollPane createEnhancedCategoriesTable() {
        String[] columns = {"ID", "Code", "Nom", "Description", "Catégorie parente", "Nb produits", "Statut"};
        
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
                
                String status = (String) getValueAt(row, 6);
                String parent = (String) getValueAt(row, 4);
                
                // Couleurs conditionnelles selon le statut
                if (status.contains("✗") || status.contains("Inactive")) {
                    comp.setBackground(new Color(255, 235, 238)); // Rouge très clair
                    if (column == 6) comp.setForeground(DANGER_COLOR);
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                    if (column == 6) comp.setForeground(SUCCESS_COLOR);
                }
                
                // Mettre en évidence les sous-catégories
                if (!parent.equals("-") && column == 2) {
                    comp.setFont(comp.getFont().deriveFont(Font.ITALIC));
                    ((JLabel) comp).setText("↳ " + getValueAt(row, 2));
                }
                
                // Centrer certaines colonnes
                if (column == 0 || column == 5 || column == 6) {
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
                    editCategory();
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
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(250);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(80);
        table.getColumnModel().getColumn(6).setPreferredWidth(80);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 0, 5));
        
        int totalCategories = categoriesList.size();
        int activeCategories = countActiveCategories();
        int subCategories = countSubCategories();
        int totalProducts = 156; // Simulé
        
        totalCategoriesLabel.setText(String.valueOf(totalCategories));
        activeCategoriesLabel.setText(String.valueOf(activeCategories));
        subCategoriesLabel.setText(String.valueOf(subCategories));
        
        statsPanel.add(createStatCard("📁 Total catégories", totalCategoriesLabel.getText(), PRIMARY_COLOR));
        statsPanel.add(createStatCard("✅ Catégories actives", activeCategoriesLabel.getText(), SUCCESS_COLOR));
        statsPanel.add(createStatCard("📂 Sous-catégories", subCategoriesLabel.getText(), ACCENT_COLOR));
        statsPanel.add(createStatCard("📦 Produits associés", String.valueOf(totalProducts), WARNING_COLOR));
        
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
    
    private int countActiveCategories() {
        int count = 0;
        for (Category c : categoriesList) {
            if (c.isActive()) count++;
        }
        return count;
    }
    
    private int countSubCategories() {
        int count = 0;
        for (Category c : categoriesList) {
            if (c.getParent() != null && !c.getParent().isEmpty()) {
                count++;
            }
        }
        return count;
    }
    
    private void loadCategoriesToTable() {
        tableModel.setRowCount(0);
        for (Category c : categoriesList) {
            int productCount = (int) (Math.random() * 50) + 5; // Simulation
            tableModel.addRow(new Object[]{
                c.getId(),
                c.getCode(),
                c.getName(),
                c.getDescription(),
                c.getParent() != null ? c.getParent() : "-",
                productCount,
                c.isActive() ? "✓ Active" : "✗ Inactive"
            });
        }
        updateResultCount();
        updateStats();
    }
    
    private void updateStats() {
        totalCategoriesLabel.setText(String.valueOf(categoriesList.size()));
        activeCategoriesLabel.setText(String.valueOf(countActiveCategories()));
        subCategoriesLabel.setText(String.valueOf(countSubCategories()));
    }
    
    private void updateResultCount() {
        if (resultCountLabel != null) {
            resultCountLabel.setText(tableModel.getRowCount() + " catégories");
        }
    }
    
    private void filterCategories() {
        String status = (String) statusFilter.getSelectedItem();
        String search = searchField.getText().trim().toLowerCase();
        
        List<Category> filtered = new ArrayList<>();
        
        for (Category c : categoriesList) {
            boolean matchStatus = status.equals("Toutes") || 
                (status.equals("Actives") && c.isActive()) ||
                (status.equals("Inactives") && !c.isActive());
            
            boolean matchSearch = search.isEmpty() || 
                                 c.getCode().toLowerCase().contains(search) ||
                                 c.getName().toLowerCase().contains(search) ||
                                 c.getDescription().toLowerCase().contains(search);
            
            if (matchStatus && matchSearch) {
                filtered.add(c);
            }
        }
        
        displayCategories(filtered);
        parent.showNotification("Filtrage appliqué: " + filtered.size() + " résultats", PRIMARY_COLOR);
    }
    
    private void displayCategories(List<Category> categories) {
        tableModel.setRowCount(0);
        for (Category c : categories) {
            int productCount = (int) (Math.random() * 50) + 5; // Simulation
            tableModel.addRow(new Object[]{
                c.getId(),
                c.getCode(),
                c.getName(),
                c.getDescription(),
                c.getParent() != null ? c.getParent() : "-",
                productCount,
                c.isActive() ? "✓ Active" : "✗ Inactive"
            });
        }
        updateResultCount();
    }
    
    private void showAddCategoryDialog() {
        JDialog dialog = new JDialog(parent, "➕ Ajouter une catégorie", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(null);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Enregistrer", ACCENT_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveCategory(formPanel, null, -1)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Nouvelle catégorie", ACCENT_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editCategory() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int categoryId = (int) table.getValueAt(selectedRow, 0);
            Category category = findCategoryById(categoryId);
            
            if (category != null) {
                showEditCategoryDialog(category, selectedRow);
            }
        } else {
            showWarningDialog("Veuillez sélectionner une catégorie à modifier");
        }
    }
    
    private void showEditCategoryDialog(Category category, int rowIndex) {
        JDialog dialog = new JDialog(parent, "✏️ Modifier la catégorie", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(category);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Mettre à jour", SECONDARY_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveCategory(formPanel, category, rowIndex)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Modifier la catégorie", SECONDARY_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private JPanel createFormPanel(Category category) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        
        // Code
        JPanel codeRow = new JPanel(new BorderLayout(10, 0));
        codeRow.setOpaque(false);
        JLabel codeLabel = new JLabel("Code catégorie:");
        codeLabel.setFont(LABEL_FONT);
        codeLabel.setPreferredSize(new Dimension(120, 30));
        
        JTextField codeField = new JTextField();
        codeField.setFont(INPUT_FONT);
        codeField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        if (category != null) {
            codeField.setText(category.getCode());
        } else {
            codeField.setText("CAT" + String.format("%03d", categoriesList.size() + 1));
        }
        
        codeRow.add(codeLabel, BorderLayout.WEST);
        codeRow.add(codeField, BorderLayout.CENTER);
        panel.add(codeRow, gbc);
        
        // Nom
        JPanel nameRow = new JPanel(new BorderLayout(10, 0));
        nameRow.setOpaque(false);
        JLabel nameLabel = new JLabel("Nom catégorie:");
        nameLabel.setFont(LABEL_FONT);
        nameLabel.setPreferredSize(new Dimension(120, 30));
        
        JTextField nameField = new JTextField();
        nameField.setFont(INPUT_FONT);
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        if (category != null) {
            nameField.setText(category.getName());
        }
        
        nameRow.add(nameLabel, BorderLayout.WEST);
        nameRow.add(nameField, BorderLayout.CENTER);
        panel.add(nameRow, gbc);
        
        // Description
        JPanel descRow = new JPanel(new BorderLayout(10, 0));
        descRow.setOpaque(false);
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(LABEL_FONT);
        descLabel.setPreferredSize(new Dimension(120, 30));
        
        JTextArea descArea = new JTextArea(3, 20);
        descArea.setFont(INPUT_FONT);
        descArea.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1, true));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        if (category != null) {
            descArea.setText(category.getDescription());
        }
        JScrollPane descScroll = new JScrollPane(descArea);
        
        descRow.add(descLabel, BorderLayout.WEST);
        descRow.add(descScroll, BorderLayout.CENTER);
        panel.add(descRow, gbc);
        
        // Catégorie parente
        JPanel parentRow = new JPanel(new BorderLayout(10, 0));
        parentRow.setOpaque(false);
        JLabel parentLabel = new JLabel("Catégorie parente:");
        parentLabel.setFont(LABEL_FONT);
        parentLabel.setPreferredSize(new Dimension(120, 30));
        
        // Liste des catégories pour le parent
        List<String> parentOptions = new ArrayList<>();
        parentOptions.add("- Aucune -");
        for (Category c : categoriesList) {
            if (category == null || c.getId() != category.getId()) {
                parentOptions.add(c.getName());
            }
        }
        
        JComboBox<String> parentCombo = new JComboBox<>(parentOptions.toArray(new String[0]));
        parentCombo.setFont(INPUT_FONT);
        if (category != null && category.getParent() != null) {
            parentCombo.setSelectedItem(category.getParent());
        }
        
        parentRow.add(parentLabel, BorderLayout.WEST);
        parentRow.add(parentCombo, BorderLayout.CENTER);
        panel.add(parentRow, gbc);
        
        // Statut
        JPanel statusRow = new JPanel(new BorderLayout(10, 0));
        statusRow.setOpaque(false);
        JLabel statusLabel = new JLabel("Statut:");
        statusLabel.setFont(LABEL_FONT);
        statusLabel.setPreferredSize(new Dimension(120, 30));
        
        JCheckBox statusCheck = new JCheckBox("Catégorie active");
        statusCheck.setFont(INPUT_FONT);
        statusCheck.setOpaque(false);
        if (category != null) {
            statusCheck.setSelected(category.isActive());
        } else {
            statusCheck.setSelected(true);
        }
        
        statusRow.add(statusLabel, BorderLayout.WEST);
        statusRow.add(statusCheck, BorderLayout.CENTER);
        panel.add(statusRow, gbc);
        
        return panel;
    }
    
    private boolean validateAndSaveCategory(JPanel formPanel, Category existingCategory, int rowIndex) {
        Component[] components = ((JPanel) ((JScrollPane) formPanel.getParent()).getViewport().getView()).getComponents();
        
        JTextField codeField = null;
        JTextField nameField = null;
        JTextArea descArea = null;
        JComboBox<String> parentCombo = null;
        JCheckBox statusCheck = null;
        
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel row = (JPanel) comp;
                Component center = ((BorderLayout) row.getLayout()).getLayoutComponent(BorderLayout.CENTER);
                
                if (center instanceof JTextField) {
                    if (codeField == null) {
                        codeField = (JTextField) center;
                    } else {
                        nameField = (JTextField) center;
                    }
                } else if (center instanceof JScrollPane) {
                    JScrollPane scroll = (JScrollPane) center;
                    if (scroll.getViewport().getView() instanceof JTextArea) {
                        descArea = (JTextArea) scroll.getViewport().getView();
                    }
                } else if (center instanceof JComboBox) {
                    parentCombo = (JComboBox<String>) center;
                } else if (center instanceof JCheckBox) {
                    statusCheck = (JCheckBox) center;
                }
            }
        }
        
        // Validation des champs obligatoires
        if (codeField == null || nameField == null || 
            codeField.getText().trim().isEmpty() || 
            nameField.getText().trim().isEmpty()) {
            showErrorDialog("Le code et le nom de la catégorie sont obligatoires");
            return false;
        }
        
        String code = codeField.getText().trim();
        String name = nameField.getText().trim();
        String description = descArea != null ? descArea.getText().trim() : "";
        String parent = parentCombo != null && !parentCombo.getSelectedItem().equals("- Aucune -") 
                       ? (String) parentCombo.getSelectedItem() : null;
        boolean active = statusCheck != null && statusCheck.isSelected();
        
        if (existingCategory == null) {
            // Ajout
            int newId = categoriesList.size() + 1;
            Category newCategory = new Category(newId, code, name, description, parent, active);
            categoriesList.add(newCategory);
            loadCategoriesToTable();
            showSuccessDialog("Catégorie ajoutée avec succès!\nNom: " + name);
            parent.showNotification("Catégorie ajoutée: " + name, ACCENT_COLOR);
        } else {
            // Modification
            existingCategory.setCode(code);
            existingCategory.setName(name);
            existingCategory.setDescription(description);
            existingCategory.setParent(parent);
            existingCategory.setActive(active);
            
            // Mise à jour du tableau
            updateTableRow(rowIndex, existingCategory);
            showSuccessDialog("Catégorie modifiée avec succès!");
            parent.showNotification("Catégorie modifiée: " + name, SECONDARY_COLOR);
        }
        
        filterCategories(); // Rafraîchir les filtres
        updateStats();
        return true;
    }
    
    private void updateTableRow(int row, Category c) {
        int productCount = (int) (Math.random() * 50) + 5; // Simulation
        tableModel.setValueAt(c.getCode(), row, 1);
        tableModel.setValueAt(c.getName(), row, 2);
        tableModel.setValueAt(c.getDescription(), row, 3);
        tableModel.setValueAt(c.getParent() != null ? c.getParent() : "-", row, 4);
        tableModel.setValueAt(productCount, row, 5);
        tableModel.setValueAt(c.isActive() ? "✓ Active" : "✗ Inactive", row, 6);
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
    
    private void deleteCategory() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String categoryName = (String) table.getValueAt(selectedRow, 2);
            int categoryId = (int) table.getValueAt(selectedRow, 0);
            int productCount = (int) table.getValueAt(selectedRow, 5);
            
            // Vérifier si la catégorie a des sous-catégories
            boolean hasSubCategories = false;
            for (Category c : categoriesList) {
                if (c.getParent() != null && c.getParent().equals(categoryName)) {
                    hasSubCategories = true;
                    break;
                }
            }
            
            String warningMessage = "<html><div style='text-align: center; padding: 10px;'>" +
                "<h3 style='color: #e74c3c;'>⚠️ Confirmation de suppression</h3>" +
                "<p>Êtes-vous sûr de vouloir supprimer la catégorie :</p>" +
                "<p><b>" + categoryName + "</b></p>";
            
            if (productCount > 0) {
                warningMessage += "<p style='color: #e74c3c;'>⚠️ " + productCount + " produits associés</p>";
            }
            
            if (hasSubCategories) {
                warningMessage += "<p style='color: #e74c3c;'>⚠️ Cette catégorie a des sous-catégories</p>";
            }
            
            warningMessage += "<p style='color: #7f8c8d; font-size: 11px;'>Cette action est irréversible !</p>" +
                "</div></html>";
            
            int confirm = JOptionPane.showConfirmDialog(parent, 
                warningMessage, 
                "Confirmation de suppression", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                Category categoryToRemove = findCategoryById(categoryId);
                if (categoryToRemove != null) {
                    categoriesList.remove(categoryToRemove);
                }
                
                loadCategoriesToTable();
                showSuccessDialog("Catégorie supprimée avec succès!");
                parent.showNotification("Catégorie supprimée: " + categoryName, DANGER_COLOR);
            }
        } else {
            showWarningDialog("Veuillez sélectionner une catégorie à supprimer");
        }
    }
    
    private void searchCategories() {
        filterCategories();
    }
    
    private void showCategoryTree() {
        JDialog dialog = new JDialog(parent, "🌲 Arborescence des catégories", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel treePanel = new JPanel();
        treePanel.setBackground(CARD_BACKGROUND);
        treePanel.setLayout(new BoxLayout(treePanel, BoxLayout.Y_AXIS));
        treePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Construire l'arborescence
        List<Category> rootCategories = new ArrayList<>();
        for (Category c : categoriesList) {
            if (c.getParent() == null || c.getParent().isEmpty()) {
                rootCategories.add(c);
            }
        }
        
        for (Category root : rootCategories) {
            addCategoryToTree(treePanel, root, 0);
        }
        
        JScrollPane scrollPane = new JScrollPane(treePanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        
        dialog.add(createDialogHeader("Arborescence des catégories", PRIMARY_COLOR), BorderLayout.NORTH);
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.setVisible(true);
    }
    
    private void addCategoryToTree(JPanel panel, Category category, int level) {
        JPanel categoryPanel = new JPanel(new BorderLayout());
        categoryPanel.setOpaque(false);
        categoryPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < level; i++) {
            indent.append("    ");
        }
        
        JLabel catLabel = new JLabel(indent.toString() + "📁 " + category.getName() + 
                                     (category.isActive() ? "" : " (inactive)"));
        catLabel.setFont(new Font("Segoe UI", level == 0 ? Font.BOLD : Font.PLAIN, 12));
        catLabel.setForeground(category.isActive() ? TEXT_PRIMARY : TEXT_SECONDARY);
        
        JLabel countLabel = new JLabel("(" + ((int)(Math.random() * 50) + 5) + " produits)");
        countLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        countLabel.setForeground(TEXT_SECONDARY);
        
        categoryPanel.add(catLabel, BorderLayout.WEST);
        categoryPanel.add(countLabel, BorderLayout.EAST);
        
        panel.add(categoryPanel);
        panel.add(Box.createVerticalStrut(5));
        
        // Ajouter les sous-catégories
        for (Category c : categoriesList) {
            if (c.getParent() != null && c.getParent().equals(category.getName())) {
                addCategoryToTree(panel, c, level + 1);
            }
        }
    }
    
    private Category findCategoryById(int id) {
        for (Category c : categoriesList) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    
    private void refreshTable() {
        loadCategoriesToTable();
        searchField.setText("");
        statusFilter.setSelectedIndex(0);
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
    
    // Classe interne Category
    private static class Category {
        private int id;
        private String code;
        private String name;
        private String description;
        private String parent;
        private boolean active;
        
        public Category(int id, String code, String name, String description, String parent, boolean active) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.description = description;
            this.parent = parent;
            this.active = active;
        }
        
        // Getters
        public int getId() { return id; }
        public String getCode() { return code; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getParent() { return parent; }
        public boolean isActive() { return active; }
        
        // Setters
        public void setCode(String code) { this.code = code; }
        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setParent(String parent) { this.parent = parent; }
        public void setActive(boolean active) { this.active = active; }
    }
}