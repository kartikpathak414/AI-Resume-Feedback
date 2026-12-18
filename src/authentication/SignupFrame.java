
package airestume.authentication;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SignupFrame extends JFrame {

    private final Color blue = new Color(55, 125, 255);
    private final Color purple = new Color(135, 85, 255);
    private final Color white = Color.WHITE;
    private final Color muted = new Color(195, 205, 225);

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    public SignupFrame() {
        setTitle("AI Resume Feedback | Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setMinimumSize(new Dimension(850, 650));
        setLocationRelativeTo(null);

        Background background = new Background();
        background.setLayout(new GridBagLayout());
        background.add(createSignupCard());

        setContentPane(background);
        setVisible(true);
    }

    private JPanel createSignupCard() {

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(19, 28, 55));
        card.setBorder(new EmptyBorder(35, 45, 35, 45));
        card.setPreferredSize(new Dimension(460, 590));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(7, 0, 7, 0);

        JLabel heading = new JLabel(
                "Create Account", SwingConstants.CENTER
        );
        heading.setFont(new Font("SansSerif", Font.BOLD, 29));
        heading.setForeground(white);

        JLabel subtitle = new JLabel(
                "Start improving your resume today.",
                SwingConstants.CENTER
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(muted);

        gbc.gridy = 0;
        card.add(heading, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(5, 0, 25, 0);
        card.add(subtitle, gbc);

        gbc.insets = new Insets(7, 0, 7, 0);

        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        addField(card, gbc, "Full Name", nameField, 2);
        addField(card, gbc, "Email Address", emailField, 4);
        addField(card, gbc, "Password", passwordField, 6);
        addField(card, gbc, "Confirm Password",
                confirmPasswordField, 8);

        JButton signupButton = createButton("CREATE ACCOUNT");
        signupButton.addActionListener(e -> signup());

        gbc.gridy = 10;
        gbc.insets = new Insets(25, 0, 10, 0);
        card.add(signupButton, gbc);

        JLabel loginText = new JLabel(
                "Already have an account? Login",
                SwingConstants.CENTER
        );
        loginText.setForeground(muted);
        loginText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        loginText.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginText.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                new LoginFrame();
                dispose();
            }
        });

        gbc.gridy = 11;
        gbc.insets = new Insets(15, 0, 5, 0);
        card.add(loginText, gbc);

        return card;
    }

    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            String label,
            JComponent field,
            int row
    ) {

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setForeground(white);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        gbc.gridy = row;
        gbc.insets = new Insets(7, 0, 2, 0);
        panel.add(fieldLabel, gbc);

        field.setPreferredSize(new Dimension(350, 39));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBackground(new Color(32, 43, 75));
        field.setForeground(white);
        field.setBorder(new EmptyBorder(8, 12, 8, 12));

        if (field instanceof JTextField) {
            ((JTextField) field).setCaretColor(white);
        }

        gbc.gridy = row + 1;
        gbc.insets = new Insets(2, 0, 8, 0);
        panel.add(field, gbc);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(white);
        button.setBackground(blue);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 20, 14, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(purple);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(blue);
            }
        });

        return button;
    }

    private void signup() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword =
                new String(confirmPasswordField.getPassword());

        if (name.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address."
            );
            return;
        }

        if (password.length() < 8) {
            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 8 characters."
            );
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match."
            );
            return;
        }

        boolean success = AuthService.signup(name, email, password);

        if (!success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Account creation failed. The email may already exist "
                            + "or the database may be unavailable."
            );
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Account created successfully! Please login."
        );

        new LoginFrame();
        dispose();
    }

    private class Background extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(8, 15, 38),
                    getWidth(), getHeight(), new Color(43, 25, 85)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, getWidth(), getHeight());

            drawGlow(g2, 100, 100, 350, blue);
            drawGlow(
                    g2,
                    getWidth() - 350,
                    getHeight() - 300,
                    450,
                    purple
            );

            g2.dispose();
        }

        private void drawGlow(
                Graphics2D g2,
                int x,
                int y,
                int size,
                Color color
        ) {

            for (int i = size; i > 0; i -= 5) {
                float alpha =
                        0.012f * (1.0f - (float) i / size);

                g2.setComposite(AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        alpha
                ));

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
    }
}
