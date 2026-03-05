package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class DashboardPanel extends JPanel {
    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Color CARD_BACKGROUND = Color.WHITE;
    private static final Color BORDER_COLOR = new Color(220, 220, 220);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font CARD_TITLE_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font CARD_VALUE_FONT = new Font("Segoe UI Semibold", Font.BOLD, 18);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);

    public static Color getPRIMARY_COLOR() {
        return PRIMARY_COLOR;
    }

    public DashboardPanel(admin parent, String username, String role) {
        setLayout(new BorderLayout(0, 15));
        setBackground(new Color(245, 250, 255));
        
        // En-tête
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        
        JLabel title = new JLabel("Tableau de bord");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_COLOR);
        
        JLabel dateDisplay = new JLabel(LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEEE d MMMM yyyy")));
        dateDisplay.setFont(new Font("Segoe UI Light", Font.PLAIN, 13));
        dateDisplay.setForeground(Color.GRAY);
        
        header.add(title, BorderLayout.WEST);
        header.add(dateDisplay, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);
        
        // Cartes de statistiques
        JPanel cardsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));
        
        cardsPanel.add(createStatCard("💰", "Chiffre d'affaires", "1 245 500 FCFA", "+12%", true));
        cardsPanel.add(createStatCard("📦", "Produits en stock", "234", "8 en alerte", false));
        cardsPanel.add(createStatCard("🛒", "Ventes aujourd'hui", "45", "+23%", true));
        cardsPanel.add(createStatCard("👥", "Clients", "128", "+5 nouveaux", true));
        cardsPanel.add(createStatCard("📊", "Commandes", "12", "4 en attente", false));
        cardsPanel.add(createStatCard("🚚", "Fournisseurs", "18", "3 actifs", false));
        cardsPanel.add(createStatCard("⚠️", "Stock faible", "8", "À réapprovisionner", false));
        cardsPanel.add(createStatCard("📈", "Bénéfice", "325 000 FCFA", "+18%", true));
        
        add(cardsPanel, BorderLayout.CENTER);
    }
    
    private JPanel createStatCard(String icon, String title, String value, String trend, boolean positive) {
        JPanel card = new JPanel(new BorderLayout(5, 8));
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(CARD_TITLE_FONT);
        titleLabel.setForeground(Color.GRAY);
        
        topPanel.add(iconLabel, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(CARD_VALUE_FONT);
        valueLabel.setForeground(TEXT_COLOR);
        
        JLabel trendLabel = new JLabel(trend);
        trendLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        trendLabel.setForeground(positive ? SUCCESS_COLOR : WARNING_COLOR);
        trendLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        bottomPanel.add(valueLabel, BorderLayout.WEST);
        bottomPanel.add(trendLabel, BorderLayout.EAST);
        
        card.add(topPanel, BorderLayout.NORTH);
        card.add(bottomPanel, BorderLayout.SOUTH);
        
        return card;
    }
}