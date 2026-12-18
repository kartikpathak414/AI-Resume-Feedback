
package airestume;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame() {

        setTitle("AI Resume Feedback");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(800, 500));
        setResizable(true);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        // Header
        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(new Color(35, 45, 65));
        header.setPreferredSize(new Dimension(0, 80));

        JLabel title = new JLabel("AI RESUME FEEDBACK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        header.add(title);

        // Center content
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(new Color(245, 247, 250));

        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(
                new BoxLayout(welcomePanel, BoxLayout.Y_AXIS)
        );
        welcomePanel.setBackground(new Color(245, 247, 250));

        JLabel welcomeLabel =
                new JLabel("Welcome to AI Resume Feedback");

        welcomeLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(
                "Analyze your resume and get intelligent feedback."
        );

        descriptionLabel.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton startButton =
                new JButton("START RESUME ANALYSIS");

        startButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        startButton.setFocusPainted(false);
        startButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        startButton.addActionListener(e -> {
            dispose();
            new UploadFrame();
        });

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(Box.createVerticalStrut(15));
        welcomePanel.add(descriptionLabel);
        welcomePanel.add(Box.createVerticalStrut(35));
        welcomePanel.add(startButton);

        contentPanel.add(welcomePanel);

        // Footer
        JPanel footerPanel = new JPanel(new GridBagLayout());
        footerPanel.setBackground(new Color(245, 247, 250));
        footerPanel.setPreferredSize(new Dimension(0, 45));

        JLabel footer = new JLabel("AI Resume Feedback System");

        footer.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        footerPanel.add(footer);

        // Add components
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }
}
