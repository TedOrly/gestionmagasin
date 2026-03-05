package view;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

/**
 * Interface de connexion professionnelle pour le système de gestion de magasin
 * @author Votre Nom
 * @version 5.0
 */
public class connexion extends JFrame {
    
    // Constantes de configuration - Palette de couleurs moderne
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color PRIMARY_DARK = new Color(41, 128, 185);
    private static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color ERROR_COLOR = new Color(231, 76, 60);
    private static final Color WARNING_COLOR = new Color(241, 196, 15);
    public static Color getWarningColor() {
        return WARNING_COLOR;
    }

    private static final Color TEXT_COLOR = new Color(52, 73, 94);
    private static final Color PLACEHOLDER_COLOR = new Color(189, 195, 199);
    
    // Polices élégantes
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 42);
    private static final Font SUBTITLE_FONT = new Font("Segoe UI Light", Font.PLAIN, 18);
    private static final Font FORM_TITLE_FONT = new Font("Segoe UI Semibold", Font.BOLD, 28);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font BUTTON_FONT = new Font("Segoe UI Semibold", Font.BOLD, 16);
    private static final Font MESSAGE_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font VERSION_FONT = new Font("Segoe UI Light", Font.PLAIN, 11);

    public static Color getSECONDARY_COLOR() {
        return SECONDARY_COLOR;
    }
    
    // Composants UI
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    private JLabel messageLabel;
    private JCheckBox showPasswordCheckBox;
    
    // Constantes de connexion
    private static final String[][] USERS = {
        {"admin", "admin123", "ADMINISTRATEUR"},
        {"gerant", "gerant123", "GERANT"},
        {"caissier", "caissier123", "CAISSIER"}
    };
    
    private int loginAttempts = 0;
    private static final int MAX_ATTEMPTS = 3;
    private Timer lockTimer;
    
    public connexion() {
        initComponents();
        setupWindow();
        setupAnimations();
    }
    
    private void initComponents() {
        setTitle("Gestion de Magasin - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 850);
        setResizable(false);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 650, 850, 40, 40));
        
        // Panneau principal avec fond dégradé sophistiqué
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Dégradé diagonal élégant
                GradientPaint gp = new GradientPaint(0, 0, PRIMARY_DARK, 
                                                      getWidth(), getHeight(), new Color(25, 42, 86));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Effet de particules subtil
                g2d.setColor(new Color(255, 255, 255, 15));
                for (int i = 0; i < 30; i++) {
                    int x = (int)(Math.random() * getWidth());
                    int y = (int)(Math.random() * getHeight());
                    int size = (int)(Math.random() * 3) + 1;
                    g2d.fillOval(x, y, size, size);
                }
                
                g2d.dispose();
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 60, 15, 60);
        
        // Logo et titre
        JPanel logoPanel = createLogoPanel();
        mainPanel.add(logoPanel, gbc);
        
        // Espacement
        gbc.insets = new Insets(5, 60, 5, 60);
        mainPanel.add(Box.createVerticalStrut(10), gbc);
        
        // Panneau de formulaire
        JPanel formPanel = createFormPanel();
        formPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.gridwidth = GridBagConstraints.REMAINDER;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formGbc.insets = new Insets(12, 30, 12, 30);
        
        // Titre du formulaire avec séparateur
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel formTitle = new JLabel("CONNEXION", SwingConstants.CENTER);
        formTitle.setFont(FORM_TITLE_FONT);
        formTitle.setForeground(PRIMARY_DARK);
        formTitle.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        titlePanel.add(formTitle, BorderLayout.CENTER);
        
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(200, 200, 200));
        separator.setPreferredSize(new Dimension(300, 1));
        titlePanel.add(separator, BorderLayout.SOUTH);
        
        formPanel.add(titlePanel, formGbc);
        
        // Champ Nom d'utilisateur
        JPanel userPanel = createInputPanel("👤");
        usernameField = createStyledTextField("Nom d'utilisateur");
        usernameField.setPreferredSize(new Dimension(300, 50));
        userPanel.add(usernameField, BorderLayout.CENTER);
        formPanel.add(userPanel, formGbc);
        
        // Champ Mot de passe
        JPanel passPanel = createInputPanel("🔒");
        passwordField = createStyledPasswordField("Mot de passe");
        passwordField.setPreferredSize(new Dimension(300, 50));
        passPanel.add(passwordField, BorderLayout.CENTER);
        formPanel.add(passPanel, formGbc);
        
        // Options
        JPanel optionsPanel = new JPanel(new BorderLayout());
        optionsPanel.setOpaque(false);
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));
        
        showPasswordCheckBox = new JCheckBox("Afficher le mot de passe");
        showPasswordCheckBox.setFont(LABEL_FONT);
        showPasswordCheckBox.setForeground(TEXT_COLOR);
        showPasswordCheckBox.setOpaque(false);
        showPasswordCheckBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showPasswordCheckBox.addActionListener(e -> togglePasswordVisibility());
        
        JLabel forgotLabel = new JLabel("Mot de passe oublié ?");
        forgotLabel.setFont(LABEL_FONT);
        forgotLabel.setForeground(PRIMARY_COLOR);
        forgotLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        forgotLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showInfoDialog();
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                forgotLabel.setForeground(PRIMARY_DARK);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                forgotLabel.setForeground(PRIMARY_COLOR);
            }
        });
        
        optionsPanel.add(showPasswordCheckBox, BorderLayout.WEST);
        optionsPanel.add(forgotLabel, BorderLayout.EAST);
        
        formPanel.add(optionsPanel, formGbc);
        
        // Message d'état avec icône
        JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        messagePanel.setOpaque(false);
        
        JLabel messageIcon = new JLabel("ℹ️");
        messageIcon.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageIcon.setForeground(PLACEHOLDER_COLOR);
        
        messageLabel = new JLabel(" ", SwingConstants.CENTER);
        messageLabel.setFont(MESSAGE_FONT);
        messageLabel.setForeground(ERROR_COLOR);
        
        messagePanel.add(messageIcon);
        messagePanel.add(messageLabel);
        
        formPanel.add(messagePanel, formGbc);
        
        // Boutons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        
        loginButton = createStyledButton("SE CONNECTER", PRIMARY_COLOR, Color.WHITE);
        cancelButton = createStyledButton("ANNULER", new Color(230, 230, 230), TEXT_COLOR);
        
        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);
        
        formPanel.add(buttonPanel, formGbc);
        
        mainPanel.add(formPanel, gbc);
        
        // Version et copyright
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        JLabel versionLabel = new JLabel("Version 5.0.0", SwingConstants.CENTER);
        versionLabel.setFont(VERSION_FONT);
        versionLabel.setForeground(new Color(255, 255, 255, 150));
        
        JLabel copyrightLabel = new JLabel("© 2025 Gestion Magasin. Tous droits réservés.", SwingConstants.CENTER);
        copyrightLabel.setFont(VERSION_FONT);
        copyrightLabel.setForeground(new Color(255, 255, 255, 100));
        
        footerPanel.add(versionLabel, BorderLayout.NORTH);
        footerPanel.add(copyrightLabel, BorderLayout.SOUTH);
        
        mainPanel.add(footerPanel, gbc);
        
        // Barre de titre personnalisée
        JPanel titleBar = createTitleBar();
        add(titleBar, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        
        // Listeners
        setupListeners();
    }
    
    private JPanel createTitleBar() {
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setOpaque(false);
        titleBar.setPreferredSize(new Dimension(getWidth(), 50));
        titleBar.setBorder(BorderFactory.createEmptyBorder(15, 20, 0, 20));
        
        JLabel titleLabel = new JLabel("🔐 Connexion sécurisée");
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        controlPanel.setOpaque(false);
        
        JButton minimizeBtn = createTitleBarButton("−");
        JButton closeBtn = createTitleBarButton("×");
        
        minimizeBtn.addActionListener(e -> setState(JFrame.ICONIFIED));
        closeBtn.addActionListener(e -> confirmExit());
        
        controlPanel.add(minimizeBtn);
        controlPanel.add(closeBtn);
        
        titleBar.add(titleLabel, BorderLayout.WEST);
        titleBar.add(controlPanel, BorderLayout.EAST);
        
        // Permettre le déplacement de la fenêtre
        MouseAdapter ma = new MouseAdapter() {
            private Point startPoint;
            
            @Override
            public void mousePressed(MouseEvent e) {
                startPoint = e.getPoint();
            }
            
            @Override
            public void mouseDragged(MouseEvent e) {
                Point currentPoint = e.getLocationOnScreen();
                setLocation(currentPoint.x - startPoint.x, currentPoint.y - startPoint.y);
            }
        };
        
        titleBar.addMouseListener(ma);
        titleBar.addMouseMotionListener(ma);
        
        return titleBar;
    }
    
    private JButton createTitleBarButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 0, 0, 0));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(35, 35));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(255, 255, 255, 30));
                button.setContentAreaFilled(true);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setContentAreaFilled(false);
            }
        });
        
        return button;
    }
    
    private JPanel createLogoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        // Icône avec animation subtile (ombres)
        JLabel iconLabel = new JLabel("🏬", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 90));
        iconLabel.setForeground(Color.WHITE);
        
        // Effet d'ombre pour le texte
        JPanel titleContainer = new JPanel(new GridBagLayout());
        titleContainer.setOpaque(false);
        
        JLabel titleLabel = new JLabel("GESTION MAGASIN", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel shadowLabel = new JLabel("GESTION MAGASIN", SwingConstants.CENTER);
        shadowLabel.setFont(TITLE_FONT);
        shadowLabel.setForeground(new Color(0, 0, 0, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        titleContainer.add(shadowLabel, gbc);
        titleContainer.add(titleLabel, gbc);
        
        JLabel subtitleLabel = new JLabel("Système de gestion intégré", SwingConstants.CENTER);
        subtitleLabel.setFont(SUBTITLE_FONT);
        subtitleLabel.setForeground(new Color(255, 255, 255, 220));
        
        panel.add(iconLabel, BorderLayout.NORTH);
        panel.add(titleContainer, BorderLayout.CENTER);
        panel.add(subtitleLabel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fond blanc avec transparence subtile
                g2d.setColor(new Color(255, 255, 255, 250));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                // Ombre portée légère
                g2d.setColor(new Color(0, 0, 0, 20));
                g2d.drawRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 25, 25);
                
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        
        return panel;
    }
    
    private JPanel createInputPanel(String icon) {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        iconLabel.setForeground(PRIMARY_COLOR);
        iconLabel.setPreferredSize(new Dimension(40, 40));
        
        panel.add(iconLabel, BorderLayout.WEST);
        
        return panel;
    }
    
    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setColor(PLACEHOLDER_COLOR);
                    g2.setFont(new Font("Segoe UI", Font.ITALIC, 15));
                    FontMetrics fm = g2.getFontMetrics();
                    int x = 10;
                    int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                    g2.drawString(placeholder, x, y);
                    g2.dispose();
                }
            }
        };
        
        field.setFont(LABEL_FONT);
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(PRIMARY_COLOR);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
        });
        
        return field;
    }
    
    private JPasswordField createStyledPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getPassword().length == 0 && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setColor(PLACEHOLDER_COLOR);
                    g2.setFont(new Font("Segoe UI", Font.ITALIC, 15));
                    FontMetrics fm = g2.getFontMetrics();
                    int x = 10;
                    int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                    g2.drawString(placeholder, x, y);
                    g2.dispose();
                }
            }
        };
        
        field.setFont(LABEL_FONT);
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(PRIMARY_COLOR);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setEchoChar('•');
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
        });
        
        return field;
    }
    
    private JButton createStyledButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(bgColor.brighter());
                } else {
                    g2.setColor(bgColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setFont(BUTTON_FONT);
        button.setForeground(fgColor);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(170, 55));
        
        return button;
    }
    
    private void setupWindow() {
        setLocationRelativeTo(null);
    }
    
    private void setupAnimations() {
        // Animation d'entrée en fondu
        final float[] opacity = {0};
        Timer timer = new Timer(20, e -> {
            opacity[0] += 0.05f;
            if (opacity[0] >= 1) {
                setOpacity(1.0f);
                ((Timer)e.getSource()).stop();
            } else {
                setOpacity(opacity[0]);
            }
        });
        timer.start();
    }
    
    private void setupListeners() {
        loginButton.addActionListener(e -> handleLogin());
        cancelButton.addActionListener(e -> confirmExit());
        
        // Touche Entrée pour se connecter
        KeyAdapter enterKeyListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        };
        
        usernameField.addKeyListener(enterKeyListener);
        passwordField.addKeyListener(enterKeyListener);
    }
    
    private void handleLogin() {
        if (loginAttempts >= MAX_ATTEMPTS) {
            showMessage("⚠ Compte temporairement bloqué. Réessayez dans 30 secondes.", true);
            return;
        }
        
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        startLoadingAnimation();
        
        Timer timer = new Timer(1000, evt -> {
            stopLoadingAnimation();
            
            // Vérification des identifiants
            String userRole = authenticateUser(username, password);
            
            if (userRole != null) {
                showMessage("✓ Connexion réussie ! Redirection...", false);
                loginAttempts = 0;
                animateTransition(username, userRole);
            } else {
                loginAttempts++;
                int remainingAttempts = MAX_ATTEMPTS - loginAttempts;
                
                String errorMessage;
                if (username.isEmpty() || password.isEmpty()) {
                    errorMessage = "❌ Veuillez remplir tous les champs";
                } else {
                    errorMessage = "❌ Nom d'utilisateur ou mot de passe incorrect";
                }
                
                if (remainingAttempts > 0 && !username.isEmpty() && !password.isEmpty()) {
                    errorMessage += String.format(" (%d tentative%s restante%s)", 
                        remainingAttempts, 
                        remainingAttempts > 1 ? "s" : "",
                        remainingAttempts > 1 ? "s" : "");
                }
                
                showMessage(errorMessage, true);
                
                if (loginAttempts >= MAX_ATTEMPTS) {
                    startLockTimer();
                }
                
                shakeForm();
            }
            
            ((Timer)evt.getSource()).stop();
        });
        
        timer.setRepeats(false);
        timer.start();
    }
    
    /**
     * Authentifie un utilisateur
     * @param username Nom d'utilisateur
     * @param password Mot de passe
     * @return Le rôle de l'utilisateur ou null si authentification échouée
     */
    private String authenticateUser(String username, String password) {
        for (String[] user : USERS) {
            if (user[0].equals(username) && user[1].equals(password)) {
                return user[2];
            }
        }
        return null;
    }
    
    private void startLoadingAnimation() {
        loginButton.setText("CONNEXION...");
        loginButton.setEnabled(false);
        
        Timer timer = new Timer(500, new ActionListener() {
            int dotCount = 0;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                dotCount = (dotCount + 1) % 4;
                StringBuilder dots = new StringBuilder();
                for (int i = 0; i < dotCount; i++) {
                    dots.append(".");
                }
                loginButton.setText("CONNEXION" + dots.toString());
            }
        });
        timer.start();
        
        loginButton.putClientProperty("animationTimer", timer);
    }
    
    private void stopLoadingAnimation() {
        Timer timer = (Timer) loginButton.getClientProperty("animationTimer");
        if (timer != null) {
            timer.stop();
        }
        loginButton.setText("SE CONNECTER");
        loginButton.setEnabled(true);
    }
    
    private void startLockTimer() {
        loginButton.setEnabled(false);
        
        lockTimer = new Timer(30000, e -> {
            loginAttempts = 0;
            loginButton.setEnabled(true);
            showMessage("✓ Vous pouvez maintenant réessayer", false);
            ((Timer)e.getSource()).stop();
        });
        lockTimer.setRepeats(false);
        lockTimer.start();
    }
    
    private void showMessage(String message, boolean isError) {
        messageLabel.setText(message);
        messageLabel.setForeground(isError ? ERROR_COLOR : ACCENT_COLOR);
        
        if (!message.equals(" ")) {
            Timer fadeTimer = new Timer(3000, e -> {
                messageLabel.setText(" ");
                ((Timer)e.getSource()).stop();
            });
            fadeTimer.setRepeats(false);
            fadeTimer.start();
        }
    }
    
    private void showInfoDialog() {
        String message = """
            <html>
            <div style='text-align: center; padding: 15px;'>
                <h3 style='color: #2c3e50; margin-bottom: 15px;'>🔐 RÉINITIALISATION DU MOT DE PASSE</h3>
                <p style='color: #34495e; font-size: 13px;'>Pour réinitialiser votre mot de passe, veuillez contacter l'administrateur.</p>
                <hr style='border: 1px solid #ecf0f1; margin: 15px 0;'/>
                <table style='margin: 0 auto;'>
                    <tr><td style='padding: 5px; color: #2c3e50;'>📧 Email:</td><td style='padding: 5px; color: #3498db; font-weight: bold;'>admin@magasin.com</td></tr>
                    <tr><td style='padding: 5px; color: #2c3e50;'>📞 Téléphone:</td><td style='padding: 5px; color: #3498db; font-weight: bold;'>01 23 45 67 89</td></tr>
                </table>
                <p style='color: #7f8c8d; font-size: 11px; margin-top: 15px;'>Horaires: Lundi - Vendredi, 9h - 18h</p>
            </div>
            </html>
            """;
        
        JOptionPane.showMessageDialog(this, message, "Mot de passe oublié", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void shakeForm() {
        Point originalLocation = getLocation();
        
        Timer timer = new Timer(20, new ActionListener() {
            int step = 0;
            int amplitude = 5;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                if (step < 8) {
                    int dx = (step % 2 == 0) ? amplitude : -amplitude;
                    setLocation(originalLocation.x + dx, originalLocation.y);
                    step++;
                } else {
                    setLocation(originalLocation);
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        timer.start();
    }
    
    private void animateTransition(String username, String role) {
        final float[] opacity = {1};
        Timer timer = new Timer(20, e -> {
            opacity[0] -= 0.05f;
            if (opacity[0] <= 0) {
                setOpacity(0);
                ((Timer)e.getSource()).stop();
                
                SwingUtilities.invokeLater(() -> {
                    try {
                        // Redirection vers admin.java avec les informations de l'utilisateur
                        admin adminWindow = new admin(username, role);
                        adminWindow.setVisible(true);
                        dispose();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, 
                            "Erreur lors de l'ouverture de l'application: " + ex.getMessage(), 
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                });
            } else {
                setOpacity(opacity[0]);
            }
        });
        timer.start();
    }
    
    private void animateAndExit() {
        final float[] opacity = {1};
        Timer timer = new Timer(20, e -> {
            opacity[0] -= 0.05f;
            if (opacity[0] <= 0) {
                setOpacity(0);
                ((Timer)e.getSource()).stop();
                System.exit(0);
            } else {
                setOpacity(opacity[0]);
            }
        });
        timer.start();
    }
    
    private void togglePasswordVisibility() {
        if (showPasswordCheckBox.isSelected()) {
            passwordField.setEchoChar((char) 0);
        } else {
            passwordField.setEchoChar('•');
        }
    }
    
    private void confirmExit() {
        String message = """
            <html>
            <div style='text-align: center; padding: 15px;'>
                <h3 style='color: #2c3e50; margin-bottom: 15px;'>👋 QUITTER L'APPLICATION</h3>
                <p style='color: #34495e;'>Êtes-vous sûr de vouloir quitter ?</p>
            </div>
            </html>
            """;
        
        int confirm = JOptionPane.showConfirmDialog(this,
            message,
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            animateAndExit();
        }
    }
    
    @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch"})
    public static void main(String[] args) {
        try {
            // Définir le look and feel système
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Lancer l'interface de connexion
        SwingUtilities.invokeLater(() -> {
            new connexion().setVisible(true);
        });
    }
}