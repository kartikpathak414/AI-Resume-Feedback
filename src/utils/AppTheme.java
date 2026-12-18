
package airestume.utils;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AppTheme {

    // Main colors
    public static final Color BACKGROUND = new Color(11, 17, 32);
    public static final Color SIDEBAR = new Color(15, 23, 42);
    public static final Color CARD = new Color(27, 39, 61);
    public static final Color CARD_LIGHT = new Color(36, 51, 76);

    // Accent colors
    public static final Color PRIMARY = new Color(79, 124, 255);
    public static final Color SECONDARY = new Color(146, 112, 255);
    public static final Color SUCCESS = new Color(57, 214, 160);
    public static final Color WARNING = new Color(255, 190, 92);
    public static final Color DANGER = new Color(255, 105, 120);

    // Text colors
    public static final Color TEXT = new Color(241, 245, 249);
    public static final Color MUTED = new Color(156, 172, 195);
    public static final Color BORDER = new Color(55, 69, 95);

    // Fonts
    public static final Font HEADING =
            new Font("SansSerif", Font.BOLD, 28);

    public static final Font SUBHEADING =
            new Font("SansSerif", Font.BOLD, 18);

    public static final Font BODY =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font SMALL =
            new Font("SansSerif", Font.PLAIN, 12);

    private AppTheme() {
        // Prevent object creation
    }

    // Standard panel
    public static JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        return panel;
    }

    // Rounded card
    public static JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(CARD);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        return card;
    }

    // Styled heading
    public static JLabel createHeading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(HEADING);
        label.setForeground(TEXT);
        return label;
    }

    // Styled description
    public static JLabel createDescription(String text) {
        JLabel label = new JLabel(text);
        label.setFont(BODY);
        label.setForeground(MUTED);
        return label;
    }

    // Primary button
    public static JButton createButton(String text) {
        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(PRIMARY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        button.setBorder(
                new EmptyBorder(13, 24, 13, 24)
        );

        return button;
    }

    // Standard text field
    public static JTextField createTextField() {
        JTextField field = new JTextField();

        field.setFont(BODY);
        field.setForeground(TEXT);
        field.setBackground(CARD_LIGHT);
        field.setCaretColor(Color.WHITE);
        field.setBorder(
                new EmptyBorder(13, 15, 13, 15)
        );

        return field;
    }
}
