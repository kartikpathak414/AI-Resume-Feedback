
package airestume.authentication;

import airestume.dashboard.DashBoardFrame;
import airestume.database.UserDAO;
import airestume.models.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;

public class LoginFrame extends JFrame {

    private final Color BLUE = new Color(55, 125, 255);
    private final Color PURPLE = new Color(145, 75, 255);
    private final Color WHITE = Color.WHITE;
    private final Color MUTED = new Color(185, 195, 220);

    private JTextField emailField;
    private JPasswordField passwordField;

    private final UserDAO userDAO = new UserDAO();

    public LoginFrame() {

        setTitle("AI Resume Feedback");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 800);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);

        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(new BorderLayout());

        background.add(createNavbar(), BorderLayout.NORTH);
        background.add(createMainContent(), BorderLayout.CENTER);

        setContentPane(background);
        setVisible(true);
    }

    // NAVIGATION BAR

    private JPanel createNavbar() {

        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setOpaque(false);
        navbar.setBorder(new EmptyBorder(22, 45, 15, 45));

        JLabel logo = new JLabel("AI RESUME.");
        logo.setFont(new Font("SansSerif", Font.BOLD, 24));
        logo.setForeground(WHITE);

        JPanel links = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 5));
        links.setOpaque(false);

        String[] items = {
                "About", "Features", "Analysis", "Dashboard"
        };

        for (String item : items) {

            JButton link = new JButton(item);
            link.setFont(new Font("SansSerif", Font.PLAIN, 13));
            link.setForeground(MUTED);
            link.setContentAreaFilled(false);
            link.setBorderPainted(false);
            link.setFocusPainted(false);
            link.setCursor(new Cursor(Cursor.HAND_CURSOR));

            links.add(link);
        }

        JButton loginNav = createButton("Login");
        JButton signupNav = createButton("Get Started");

        loginNav.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "You are already on the Login page."
                ));

        signupNav.addActionListener(e -> openSignup());

        links.add(loginNav);
        links.add(signupNav);

        navbar.add(logo, BorderLayout.WEST);
        navbar.add(links, BorderLayout.EAST);

        return navbar;
    }

    // MAIN CONTENT

    private JPanel createMainContent() {

        JPanel main = new JPanel(new GridBagLayout());
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(25, 30, 35, 30));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel content = new JPanel(new BorderLayout(75, 0));
        content.setOpaque(false);
        content.setPreferredSize(new Dimension(1000, 520));

        content.add(createIntroduction(), BorderLayout.CENTER);
        content.add(createLoginArea(), BorderLayout.EAST);

        main.add(content, gbc);

        return main;
    }

    // LEFT SIDE INTRODUCTION

    private JPanel createIntroduction() {

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel smallHeading = new JLabel("SMARTER CAREER. BETTER FUTURE.");
        smallHeading.setFont(new Font("SansSerif", Font.BOLD, 12));
        smallHeading.setForeground(new Color(120, 165, 255));

        JLabel title1 = new JLabel("Build a");
        JLabel title2 = new JLabel("Stronger Resume.");

        title1.setFont(new Font("SansSerif", Font.BOLD, 48));
        title2.setFont(new Font("SansSerif", Font.BOLD, 48));

        title1.setForeground(WHITE);
        title2.setForeground(new Color(135, 145, 255));

        JLabel description = new JLabel(
                "<html>Get intelligent feedback on your resume.<br>" +
                        "Discover missing skills, improve your experience<br>" +
                        "and prepare for your next career opportunity.</html>"
        );

        description.setFont(new Font("SansSerif", Font.PLAIN, 15));
        description.setForeground(MUTED);

        JLabel feature1 = createFeature("AI-powered resume feedback");
        JLabel feature2 = createFeature("Skills and keyword analysis");
        JLabel feature3 = createFeature("Personalized improvement suggestions");

        panel.add(smallHeading);
        panel.add(Box.createVerticalStrut(22));
        panel.add(title1);
        panel.add(Box.createVerticalStrut(2));
        panel.add(title2);
        panel.add(Box.createVerticalStrut(22));
        panel.add(description);
        panel.add(Box.createVerticalStrut(30));
        panel.add(feature1);
        panel.add(Box.createVerticalStrut(13));
        panel.add(feature2);
        panel.add(Box.createVerticalStrut(13));
        panel.add(feature3);

        return panel;
    }

    private JLabel createFeature(String text) {

        JLabel label = new JLabel("✦   " + text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        label.setForeground(new Color(210, 220, 245));

        return label;
    }

    // LOGIN CARD

    private JPanel createLoginArea() {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(23, 32, 63));
        card.setBorder(new EmptyBorder(35, 32, 35, 32));
        card.setPreferredSize(new Dimension(365, 475));

        JLabel heading = new JLabel("Welcome Back");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your account");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel emailLabel = createLabel("Email Address");
        emailField = createTextField("Enter your email");

        JLabel passwordLabel = createLabel("Password");
        passwordField = new JPasswordField();
        styleField(passwordField);
        passwordField.setEchoChar('•');

        JButton loginButton = createButton("LOGIN TO ACCOUNT");
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginButton.addActionListener(e -> login());

        JLabel orLabel = new JLabel("OR CONTINUE WITH");
        orLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        orLabel.setForeground(MUTED);
        orLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel socialPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        socialPanel.setOpaque(false);
        socialPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        socialPanel.add(createSocialButton("Google"));
        socialPanel.add(createSocialButton("GitHub"));
        socialPanel.add(createSocialButton("Apple"));

        JLabel signupLabel = new JLabel(
                "<html>Don't have an account? " +
                        "<font color='#8FAAFF'><b>Create Account</b></font></html>"
        );

        signupLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        signupLabel.setForeground(MUTED);
        signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        signupLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                openSignup();
            }
        });

        card.add(heading);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(28));

        card.add(emailLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(emailField);
        card.add(Box.createVerticalStrut(18));

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(25));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(23));

        card.add(orLabel);
        card.add(Box.createVerticalStrut(14));

        card.add(socialPanel);
        card.add(Box.createVerticalStrut(25));

        card.add(signupLabel);

        return card;
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JTextField createTextField(String placeholder) {

        JTextField field = new JTextField();
        field.setText("");
        field.putClientProperty("JTextField.placeholderText", placeholder);
        styleField(field);

        return field;
    }

    private void styleField(JTextField field) {

        field.setPreferredSize(new Dimension(295, 42));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setForeground(WHITE);
        field.setBackground(new Color(35, 46, 80));
        field.setCaretColor(WHITE);
        field.setBorder(new EmptyBorder(10, 12, 10, 12));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // BUTTONS

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(PURPLE);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(BLUE);
            }
        });

        return button;
    }

    private JButton createSocialButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setForeground(WHITE);
        button.setBackground(new Color(43, 54, 88));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(
                new Color(70, 85, 125)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        text + " sign-in integration will be added later."
                )
        );

        return button;
    }

    // LOGIN FUNCTIONALITY

    private void login() {

        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your email and password."
            );

            return;
        }

        User user = userDAO.findUserByEmail(email);

        if (user != null &&
                airestume.utils.PasswordUtil.verifyPassword(
                        password,
                        user.getPassword()
                )) {

            UserSession.setCurrentUser(user);

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful! Welcome, " + user.getFullName()
            );

            new DashBoardFrame();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid email or password. Please check your details.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void openSignup() {

        new SignupFrame();
        dispose();
    }

    // 3D BACKGROUND

    private class BackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(7, 15, 39),
                    getWidth(), getHeight(),
                    new Color(35, 20, 75)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, getWidth(), getHeight());

            drawGlow(g2, 100, 100, 450, BLUE);
            drawGlow(g2, getWidth() - 450, 150, 500, PURPLE);

            drawGrid(g2);
            drawOrb(g2, 90, 350, 110, BLUE);
            drawOrb(g2, getWidth() - 160, 420, 130, PURPLE);
            drawOrb(g2, getWidth() - 300, 80, 65, BLUE);

            g2.dispose();
        }

        private void drawGlow(Graphics2D g2, int x, int y,
                              int size, Color color) {

            for (int i = size; i > 0; i -= 8) {

                float alpha = 0.025f *
                        (1.0f - (float) i / size);

                g2.setComposite(
                        AlphaComposite.getInstance(
                                AlphaComposite.SRC_OVER, alpha
                        )
                );

                g2.setColor(color);

                g2.fillOval(
                        x + (size - i) / 2,
                        y + (size - i) / 2,
                        i,
                        i
                );
            }

            g2.setComposite(AlphaComposite.SrcOver);
        }

        private void drawGrid(Graphics2D g2) {

            g2.setColor(new Color(100, 130, 255, 28));
            g2.setStroke(new BasicStroke(1f));

            int centerX = getWidth() / 2;
            int horizonY = getHeight() / 2 + 100;

            for (int i = -getWidth(); i <= getWidth(); i += 65) {

                g2.drawLine(
                        centerX + i / 4,
                        horizonY,
                        centerX + i * 2,
                        getHeight()
                );
            }

            for (int y = horizonY; y < getHeight(); y += 28) {
                g2.drawLine(0, y, getWidth(), y);
            }
        }

        private void drawOrb(Graphics2D g2, int x, int y,
                             int size, Color color) {

            Graphics2D orb = (Graphics2D) g2.create();

            orb.setPaint(new RadialGradientPaint(
                    new Point2D.Float(
                            x + size * 0.32f,
                            y + size * 0.28f
                    ),
                    size,
                    new float[]{0f, 0.5f, 1f},
                    new Color[]{
                            new Color(255, 255, 255, 190),
                            color,
                            new Color(
                                    color.getRed() / 3,
                                    color.getGreen() / 3,
                                    color.getBlue() / 2,
                                    210
                            )
                    }
            ));

            orb.fill(new Ellipse2D.Double(x, y, size, size));

            orb.setColor(new Color(255, 255, 255, 100));
            orb.setStroke(new BasicStroke(2f));
            orb.draw(new Ellipse2D.Double(
                    x + 5, y + 5, size - 10, size - 10
            ));

            orb.dispose();
        }
    }
}
