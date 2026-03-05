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
 * Panneau de gestion des clients avec CRUD complet
 * Version améliorée avec design professionnel et expérience utilisateur optimisée
 * @author Votre Nom
 * @version 2.0
 */
public class CustomersPanel extends JPanel {
    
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
    private final admin parent;
    private JComboBox<String> statusFilter;
    private JComboBox<String> cityFilter;
    
    // Liste des clients en mémoire
    @SuppressWarnings("FieldMayBeFinal")
    private List<Customer> customersList;
    
    public CustomersPanel(admin parent, String username, String role) {
        this.parent = parent;
        this.customersList = new ArrayList<>();
        initializeCustomers();
        
        setLayout(new BorderLayout(0, 15));
        setBackground(CONTENT_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête avec boutons
        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);
        
        // Panneau de recherche et filtres
        JPanel searchPanel = createEnhancedSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Tableau des clients
        JScrollPane scrollPane = createEnhancedCustomersTable();
        add(scrollPane, BorderLayout.CENTER);
        
        // Panneau de statistiques
        JPanel statsPanel = createStatsPanel();
        add(statsPanel, BorderLayout.SOUTH);
    }
    
    private void initializeCustomers() {
        customersList.add(new Customer(1, "C001", "Dupont Jean", "06 12 34 56 78", 
            "jean.dupont@email.com", "12 Rue de Paris", "Paris", 150, true));
        customersList.add(new Customer(2, "C002", "Martin Sophie", "06 23 45 67 89", 
            "sophie.martin@email.com", "25 Avenue de la République", "Lyon", 75, true));
        customersList.add(new Customer(3, "C003", "Bernard Pierre", "06 34 56 78 90", 
            "pierre.bernard@email.com", "8 Boulevard National", "Marseille", 200, true));
        customersList.add(new Customer(4, "C004", "Petit Lucas", "06 45 67 89 01", 
            "lucas.petit@email.com", "15 Rue Victor Hugo", "Bordeaux", 50, true));
        customersList.add(new Customer(5, "C005", "Dubois Marie", "06 56 78 90 12", 
            "marie.dubois@email.com", "3 Place de la Mairie", "Lille", 0, false));
        customersList.add(new Customer(6, "C006", "Moreau Julie", "06 67 89 01 23", 
            "julie.moreau@email.com", "42 Rue Gambetta", "Toulouse", 320, true));
        customersList.add(new Customer(7, "C007", "Lefebvre Paul", "06 78 90 12 34", 
            "paul.lefebvre@email.com", "7 Rue de la Gare", "Nantes", 95, true));
        customersList.add(new Customer(8, "C008", "Garcia Maria", "06 89 01 23 45", 
            "maria.garcia@email.com", "18 Avenue Jean Jaurès", "Strasbourg", 45, true));
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 15, 5));
        
        // Titre avec sous-titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel title = new JLabel("👥 Gestion des clients");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        
        JLabel subtitle = new JLabel("Gérez votre fichier clients et suivez leur fidélité");
        subtitle.setFont(SUBTITLE_FONT);
        subtitle.setForeground(TEXT_SECONDARY);
        
        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(subtitle, BorderLayout.SOUTH);
        
        // Panneau de boutons avec design moderne
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        buttonPanel.setOpaque(false);
        
        JButton addBtn = createEnhancedButton("➕", "Nouveau client", PRIMARY_COLOR, PRIMARY_DARK);
        JButton editBtn = createEnhancedButton("✏️", "Modifier", SECONDARY_COLOR, SECONDARY_LIGHT);
        JButton deleteBtn = createEnhancedButton("🗑️", "Supprimer", DANGER_COLOR, DANGER_LIGHT);
        JButton historyBtn = createEnhancedButton("📜", "Historique", ACCENT_COLOR, ACCENT_LIGHT);
        JButton refreshBtn = createEnhancedButton("🔄", "Actualiser", INFO_COLOR, PRIMARY_DARK);
        
        addBtn.addActionListener(e -> showAddCustomerDialog());
        editBtn.addActionListener(e -> editCustomer());
        deleteBtn.addActionListener(e -> deleteCustomer());
        historyBtn.addActionListener(e -> showCustomerHistory());
        refreshBtn.addActionListener(e -> refreshTable());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(refreshBtn);
        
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
        
        // Filtre par statut
        filterPanel.add(new JLabel("📊 Statut:"));
        statusFilter = new JComboBox<>(new String[]{"Tous", "Actifs", "Inactifs"});
        statusFilter.setFont(INPUT_FONT);
        statusFilter.setPreferredSize(new Dimension(120, 35));
        statusFilter.addActionListener(e -> filterCustomers());
        
        // Filtre par ville
        filterPanel.add(new JLabel("📍 Ville:"));
        cityFilter = new JComboBox<>(new String[]{"Toutes", "Paris", "Lyon", "Marseille", "Bordeaux", "Lille", "Toulouse", "Nantes", "Strasbourg"});
        cityFilter.setFont(INPUT_FONT);
        cityFilter.setPreferredSize(new Dimension(120, 35));
        cityFilter.addActionListener(e -> filterCustomers());
        
        // Champ de recherche
        searchField = new JTextField();
        searchField.setFont(INPUT_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher par nom, téléphone ou email...");
        
        JButton searchBtn = createEnhancedButton("🔍", "Rechercher", PRIMARY_COLOR, PRIMARY_DARK);
        searchBtn.setPreferredSize(new Dimension(120, 38));
        searchBtn.addActionListener(e -> searchCustomers());
        
        // Résultats de recherche
        resultCountLabel = new JLabel(customersList.size() + " clients");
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
    
    private JScrollPane createEnhancedCustomersTable() {
        String[] columns = {"ID", "Code", "Nom complet", "Téléphone", "Email", "Ville", "Points", "Statut"};
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        loadCustomersToTable();
        
        table = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                
                String status = (String) getValueAt(row, 7);
                int points = (int) getValueAt(row, 6);
                
                // Couleurs conditionnelles selon le statut et les points
                if (status.contains("✗") || status.contains("Inactif")) {
                    comp.setBackground(new Color(255, 235, 238)); // Rouge très clair
                    if (column == 7) comp.setForeground(DANGER_COLOR);
                } else {
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                    if (column == 7) comp.setForeground(SUCCESS_COLOR);
                }
                
                // Coloration des points de fidélité
                if (column == 6) {
                    if (points >= 200) {
                        comp.setForeground(new Color(39, 174, 96)); // Or
                    } else if (points >= 100) {
                        comp.setForeground(new Color(52, 152, 219)); // Argent
                    } else {
                        comp.setForeground(TEXT_PRIMARY);
                    }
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
                    editCustomer();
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
        table.getColumnModel().getColumn(3).setPreferredWidth(120);
        table.getColumnModel().getColumn(4).setPreferredWidth(200);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(6).setPreferredWidth(70);
        table.getColumnModel().getColumn(7).setPreferredWidth(80);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        return scrollPane;
    }
    
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 0, 5));
        
        int totalCustomers = customersList.size();
        int activeCustomers = countActiveCustomers();
        int totalPoints = calculateTotalPoints();
        int avgPoints = totalCustomers > 0 ? totalPoints / totalCustomers : 0;
        
        statsPanel.add(createStatCard("👥 Total clients", String.valueOf(totalCustomers), PRIMARY_COLOR));
        statsPanel.add(createStatCard("✅ Clients actifs", String.valueOf(activeCustomers), SUCCESS_COLOR));
        statsPanel.add(createStatCard("⭐ Points total", String.valueOf(totalPoints), WARNING_COLOR));
        statsPanel.add(createStatCard("📊 Moyenne points", String.valueOf(avgPoints), ACCENT_COLOR));
        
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
    
    private int countActiveCustomers() {
        int count = 0;
        for (Customer c : customersList) {
            if (c.isActive()) count++;
        }
        return count;
    }
    
    private int calculateTotalPoints() {
        int total = 0;
        for (Customer c : customersList) {
            total += c.getLoyaltyPoints();
        }
        return total;
    }
    
    private void loadCustomersToTable() {
        tableModel.setRowCount(0);
        for (Customer c : customersList) {
            tableModel.addRow(new Object[]{
                c.getId(),
                c.getCode(),
                c.getName(),
                c.getPhone(),
                c.getEmail(),
                c.getCity(),
                c.getLoyaltyPoints(),
                c.isActive() ? "✓ Actif" : "✗ Inactif"
            });
        }
        updateResultCount();
    }
    
    private void updateResultCount() {
        resultCountLabel.setText(tableModel.getRowCount() + " clients");
    }
    
    private void filterCustomers() {
        String status = (String) statusFilter.getSelectedItem();
        String city = (String) cityFilter.getSelectedItem();
        String search = searchField.getText().trim().toLowerCase();
        
        List<Customer> filtered = new ArrayList<>();
        
        for (Customer c : customersList) {
            boolean matchStatus = status.equals("Tous") || 
                (status.equals("Actifs") && c.isActive()) ||
                (status.equals("Inactifs") && !c.isActive());
            
            boolean matchCity = city.equals("Toutes") || c.getCity().equals(city);
            
            boolean matchSearch = search.isEmpty() || 
                                 c.getName().toLowerCase().contains(search) ||
                                 c.getPhone().contains(search) ||
                                 c.getEmail().toLowerCase().contains(search) ||
                                 c.getCode().toLowerCase().contains(search);
            
            if (matchStatus && matchCity && matchSearch) {
                filtered.add(c);
            }
        }
        
        displayCustomers(filtered);
        parent.showNotification("Filtrage appliqué: " + filtered.size() + " résultats", PRIMARY_COLOR);
    }
    
    private void displayCustomers(List<Customer> customers) {
        tableModel.setRowCount(0);
        for (Customer c : customers) {
            tableModel.addRow(new Object[]{
                c.getId(),
                c.getCode(),
                c.getName(),
                c.getPhone(),
                c.getEmail(),
                c.getCity(),
                c.getLoyaltyPoints(),
                c.isActive() ? "✓ Actif" : "✗ Inactif"
            });
        }
        updateResultCount();
    }
    
    private void showAddCustomerDialog() {
        JDialog dialog = new JDialog(parent, "➕ Ajouter un client", true);
        dialog.setSize(550, 600);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(null);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Enregistrer", ACCENT_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveCustomer(formPanel, null, -1)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Nouveau client", ACCENT_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editCustomer() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int customerId = (int) table.getValueAt(selectedRow, 0);
            Customer customer = findCustomerById(customerId);
            
            if (customer != null) {
                showEditCustomerDialog(customer, selectedRow);
            }
        } else {
            showWarningDialog("Veuillez sélectionner un client à modifier");
        }
    }
    
    private void showEditCustomerDialog(Customer customer, int rowIndex) {
        JDialog dialog = new JDialog(parent, "✏️ Modifier le client", true);
        dialog.setSize(550, 600);
        dialog.setLocationRelativeTo(parent);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = createFormPanel(customer);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(CARD_BACKGROUND);
        
        JButton saveBtn = createDialogButton("Mettre à jour", SECONDARY_COLOR);
        JButton cancelBtn = createDialogButton("Annuler", Color.GRAY);
        
        saveBtn.addActionListener(e -> {
            if (validateAndSaveCustomer(formPanel, customer, rowIndex)) {
                dialog.dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(createDialogHeader("Modifier le client", SECONDARY_COLOR), BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private JPanel createFormPanel(Customer customer) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        
        String[] labels = {"Code client:", "Nom complet:", "Téléphone:", "Email:", "Adresse:", "Ville:", "Points fidélité:", "Statut:"};
        JComponent[] fields = new JComponent[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setOpaque(false);
            
            JLabel label = new JLabel(labels[i]);
            label.setFont(LABEL_FONT);
            label.setPreferredSize(new Dimension(120, 30));
            label.setForeground(TEXT_PRIMARY);
            
            if (i == 7) { // Statut - Checkbox
                JCheckBox statusCheck = new JCheckBox("Client actif");
                statusCheck.setFont(INPUT_FONT);
                statusCheck.setOpaque(false);
                if (customer != null) {
                    statusCheck.setSelected(customer.isActive());
                } else {
                    statusCheck.setSelected(true);
                }
                fields[i] = statusCheck;
                row.add(statusCheck, BorderLayout.CENTER);
            } else {
                JTextField field = new JTextField();
                field.setFont(INPUT_FONT);
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
                
                // Pré-remplir si modification
                if (customer != null) {
                    String[] values = getCustomerValues(customer);
                    field.setText(values[i]);
                } else {
                    // Valeurs par défaut pour ajout
                    if (i == 0) {
                        field.setText("C" + String.format("%03d", customersList.size() + 1));
                    }
                    if (i == 6) field.setText("0");
                }
                fields[i] = field;
                row.add(field, BorderLayout.CENTER);
            }
            
            row.add(label, BorderLayout.WEST);
            panel.add(row, gbc);
        }
        
        return panel;
    }
    
    private String[] getCustomerValues(Customer c) {
        return new String[]{
            c.getCode(),
            c.getName(),
            c.getPhone(),
            c.getEmail(),
            c.getAddress(),
            c.getCity(),
            String.valueOf(c.getLoyaltyPoints())
        };
    }
    
    private boolean validateAndSaveCustomer(JPanel formPanel, Customer existingCustomer, int rowIndex) {
        Component[] components = ((JPanel) ((JScrollPane) formPanel.getParent()).getViewport().getView()).getComponents();
        List<JTextField> textFields = new ArrayList<>();
        JCheckBox statusCheck = null;
        
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel row = (JPanel) comp;
                Component center = ((BorderLayout) row.getLayout()).getLayoutComponent(BorderLayout.CENTER);
                if (center instanceof JTextField) {
                    textFields.add((JTextField) center);
                } else if (center instanceof JCheckBox) {
                    statusCheck = (JCheckBox) center;
                }
            }
        }
        
        // Validation des champs obligatoires
        if (textFields.get(1).getText().trim().isEmpty()) { // Nom
            showErrorDialog("Le nom du client est obligatoire");
            return false;
        }
        
        if (textFields.get(2).getText().trim().isEmpty()) { // Téléphone
            showErrorDialog("Le téléphone est obligatoire");
            return false;
        }
        
        try {
            String code = textFields.get(0).getText().trim();
            String name = textFields.get(1).getText().trim();
            String phone = textFields.get(2).getText().trim();
            String email = textFields.get(3).getText().trim();
            String address = textFields.get(4).getText().trim();
            String city = textFields.get(5).getText().trim();
            int points = Integer.parseInt(textFields.get(6).getText().trim());
            boolean active = statusCheck != null && statusCheck.isSelected();
            
            if (existingCustomer == null) {
                // Ajout
                int newId = customersList.size() + 1;
                Customer newCustomer = new Customer(newId, code, name, phone, email, address, city, points, active);
                customersList.add(newCustomer);
                loadCustomersToTable();
                showSuccessDialog("Client ajouté avec succès!\nNom: " + name);
                parent.showNotification("Client ajouté: " + name, ACCENT_COLOR);
            } else {
                // Modification
                existingCustomer.setCode(code);
                existingCustomer.setName(name);
                existingCustomer.setPhone(phone);
                existingCustomer.setEmail(email);
                existingCustomer.setAddress(address);
                existingCustomer.setCity(city);
                existingCustomer.setLoyaltyPoints(points);
                existingCustomer.setActive(active);
                
                // Mise à jour du tableau
                updateTableRow(rowIndex, existingCustomer);
                showSuccessDialog("Client modifié avec succès!");
                parent.showNotification("Client modifié: " + name, SECONDARY_COLOR);
            }
            
            filterCustomers(); // Rafraîchir les filtres
            return true;
            
        } catch (NumberFormatException ex) {
            showErrorDialog("Les points de fidélité doivent être un nombre valide");
            return false;
        }
    }
    
    private void updateTableRow(int row, Customer c) {
        tableModel.setValueAt(c.getCode(), row, 1);
        tableModel.setValueAt(c.getName(), row, 2);
        tableModel.setValueAt(c.getPhone(), row, 3);
        tableModel.setValueAt(c.getEmail(), row, 4);
        tableModel.setValueAt(c.getCity(), row, 5);
        tableModel.setValueAt(c.getLoyaltyPoints(), row, 6);
        tableModel.setValueAt(c.isActive() ? "✓ Actif" : "✗ Inactif", row, 7);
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
    
    private void deleteCustomer() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String customerName = (String) table.getValueAt(selectedRow, 2);
            int customerId = (int) table.getValueAt(selectedRow, 0);
            
            int confirm = JOptionPane.showConfirmDialog(parent,
                "<html><div style='text-align: center; padding: 10px;'>" +
                "<h3 style='color: #e74c3c;'>⚠️ Confirmation de suppression</h3>" +
                "<p>Êtes-vous sûr de vouloir supprimer le client :</p>" +
                "<p><b>" + customerName + "</b></p>" +
                "<p style='color: #7f8c8d; font-size: 11px;'>Cette action est irréversible !</p>" +
                "</div></html>",
                "Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                Customer customerToRemove = findCustomerById(customerId);
                if (customerToRemove != null) {
                    customersList.remove(customerToRemove);
                }
                
                tableModel.removeRow(selectedRow);
                updateResultCount();
                showSuccessDialog("Client supprimé avec succès!");
                parent.showNotification("Client supprimé: " + customerName, DANGER_COLOR);
            }
        } else {
            showWarningDialog("Veuillez sélectionner un client à supprimer");
        }
    }
    
    private void showCustomerHistory() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String customerName = (String) table.getValueAt(selectedRow, 2);
            int customerId = (int) table.getValueAt(selectedRow, 0);
            Customer customer = findCustomerById(customerId);
            
            JDialog dialog = new JDialog(parent, "📜 Historique des achats - " + customerName, true);
            dialog.setSize(800, 500);
            dialog.setLocationRelativeTo(parent);
            dialog.setLayout(new BorderLayout());
            
            // En-tête avec informations client
            JPanel headerPanel = new JPanel(new GridLayout(1, 4, 10, 0));
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            
            headerPanel.add(createInfoBox("Code client", customer.getCode(), Color.WHITE));
            headerPanel.add(createInfoBox("Points fidélité", String.valueOf(customer.getLoyaltyPoints()), Color.WHITE));
            headerPanel.add(createInfoBox("Total achats", "178 000 FCFA", Color.WHITE));
            headerPanel.add(createInfoBox("Dernier achat", "15/02/2025", Color.WHITE));
            
            // Tableau d'historique
            String[] columns = {"Date", "N° Facture", "Montant", "Mode paiement", "Points gagnés"};
            Object[][] data = {
                {"15/02/2025", "INV-202502-000001", "45 000 FCFA", "💳 Carte", 45},
                {"10/02/2025", "INV-202502-000005", "23 000 FCFA", "💰 Espèces", 23},
                {"05/02/2025", "INV-202502-000012", "78 000 FCFA", "📱 Mobile Money", 78},
                {"28/01/2025", "INV-202501-000045", "32 000 FCFA", "💳 Carte", 32},
                {"15/01/2025", "INV-202501-000089", "56 000 FCFA", "💰 Espèces", 56},
            };
            
            JTable historyTable = new JTable(data, columns);
            historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            historyTable.setRowHeight(35);
            historyTable.setShowGrid(false);
            
            JTableHeader historyHeader = historyTable.getTableHeader();
            historyHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
            historyHeader.setBackground(ACCENT_COLOR);
            historyHeader.setForeground(Color.WHITE);
            
            JScrollPane scrollPane = new JScrollPane(historyTable);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            // Graphique simplifié des achats
            JPanel chartPanel = createSimpleChart();
            
            dialog.add(headerPanel, BorderLayout.NORTH);
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(chartPanel, BorderLayout.SOUTH);
            
            dialog.setVisible(true);
        } else {
            showWarningDialog("Veuillez sélectionner un client");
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
    
    private JPanel createSimpleChart() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT), 
            "Évolution des achats", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 12),
            TEXT_PRIMARY
        ));
        panel.setPreferredSize(new Dimension(panel.getWidth(), 100));
        
        // Simulation de graphique à barres
        JPanel barsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        barsPanel.setBackground(CARD_BACKGROUND);
        
        String[] months = {"Jan", "Fév", "Mar", "Avr", "Mai"};
        int[] values = {45, 78, 32, 56, 89};
        Color[] colors = {PRIMARY_COLOR, ACCENT_COLOR, WARNING_COLOR, SUCCESS_COLOR, DANGER_COLOR};
        
        for (int i = 0; i < months.length; i++) {
            JPanel barContainer = new JPanel(new BorderLayout());
            barContainer.setOpaque(false);
            
            JPanel bar = new JPanel();
            bar.setBackground(colors[i % colors.length]);
            bar.setPreferredSize(new Dimension(40, values[i]));
            
            JLabel monthLabel = new JLabel(months[i], SwingConstants.CENTER);
            monthLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            
            barContainer.add(bar, BorderLayout.CENTER);
            barContainer.add(monthLabel, BorderLayout.SOUTH);
            
            barsPanel.add(barContainer);
        }
        
        panel.add(barsPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void searchCustomers() {
        filterCustomers();
    }
    
    private Customer findCustomerById(int id) {
        for (Customer c : customersList) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    
    private void refreshTable() {
        loadCustomersToTable();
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
    
    // Classe interne Customer
    private static class Customer {
        private int id;
        private String code;
        private String name;
        private String phone;
        private String email;
        private String address;
        private String city;
        private int loyaltyPoints;
        private boolean active;
        
        public Customer(int id, String code, String name, String phone, String email, 
                       String address, String city, int loyaltyPoints, boolean active) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.address = address;
            this.city = city;
            this.loyaltyPoints = loyaltyPoints;
            this.active = active;
        }
        
        // Getters
        public int getId() { return id; }
        public String getCode() { return code; }
        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
        public String getAddress() { return address; }
        public String getCity() { return city; }
        public int getLoyaltyPoints() { return loyaltyPoints; }
        public boolean isActive() { return active; }
        
        // Setters
        public void setCode(String code) { this.code = code; }
        public void setName(String name) { this.name = name; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setEmail(String email) { this.email = email; }
        public void setAddress(String address) { this.address = address; }
        public void setCity(String city) { this.city = city; }
        public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
        public void setActive(boolean active) { this.active = active; }
    }
}