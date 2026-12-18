
package airestume.dashboard;

import airestume.UploadFrame;
import airestume.authentication.LoginFrame;
import airestume.authentication.UserSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashBoardFrame extends JFrame {

    private final Color background = new Color(12, 18, 38);
    private final Color cardColor = new Color(25, 34, 62);
    private final Color blue = new Color(55, 125, 255);
    private final Color purple = new Color(135, 85, 255);
    private final Color white = Color.WHITE;
    private final Color muted = new Color(175, 185, 210);

    public DashBoardFrame() {

        if (!UserSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please login to access the dashboard."
            );
            new LoginFrame();
            dispose();
            return;
        }

        setTitle("AI Resume Feedback | Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background);

        main.add(createSidebar(), BorderLayout.WEST);
        main.add(createContent(), BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(17, 25, 49));
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBorder(new EmptyBorder(30, 20, 25, 20));

        JLabel logo = new JLabel("AI RESUME");
        logo.setFont(new Font("SansSerif", Font.BOLD, 23));
        logo.setForeground(white);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("FEEDBACK PLATFORM");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        subtitle.setForeground(muted);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

        addSidebarButton(sidebar, "Dashboard", true, () -> {});
        addSidebarButton(
                sidebar,
                "New Resume Analysis",
                false,
                this::openUpload
        );

        addSidebarButton(
                sidebar,
                "My Profile",
                false,
                () -> JOptionPane.showMessageDialog(
                        this,
                        "Profile section will be added soon."
                )
        );

        addSidebarButton(
                sidebar,
                "Settings",
                false,
                () -> JOptionPane.showMessageDialog(
                        this,
                        "Settings section will be added soon."
                )
        );

        sidebar.add(Box.createVerticalGlue());

        addSidebarButton(sidebar, "Logout", false, this::logout);

        return sidebar;
    }

    private void addSidebarButton(
            JPanel sidebar,
            String text,
            boolean selected,
            Runnable action
    ) {

        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(white);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 15, 14, 10));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        if (selected) {
            button.setBackground(blue);
        } else {
            button.setBackground(new Color(17, 25, 49));
        }

        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    private JPanel createContent() {

        JPanel content = new JPanel(new BorderLayout(0, 25));
        content.setBackground(background);
        content.setBorder(new EmptyBorder(35, 40, 35, 40));

        content.add(createHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(background);

        center.add(createWelcomePanel());
        center.add(Box.createVerticalStrut(25));
        center.add(createStatsPanel());
        center.add(Box.createVerticalStrut(25));
        center.add(createActionPanel());
        center.add(Box.createVerticalStrut(25));
        center.add(createRecentPanel());

        JScrollPane scrollPane = new JScrollPane(center);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(background);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        content.add(scrollPane, BorderLayout.CENTER);

        return content;
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(white);

        JLabel profile = new JLabel(
                "Welcome, " + UserSession.getCurrentUserName() + "   ●"
        );
        profile.setFont(new Font("SansSerif", Font.PLAIN, 14));
        profile.setForeground(muted);

        header.add(heading, BorderLayout.WEST);
        header.add(profile, BorderLayout.EAST);

        return header;
    }

    private JPanel createWelcomePanel() {

        JPanel panel = new JPanel(new BorderLayout(20, 10));
        panel.setBackground(cardColor);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel title = new JLabel(
                "Welcome, " + UserSession.getCurrentUserName() + "!"
        );
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(white);

        JLabel description = new JLabel(
                "Improve your resume and move closer to your career goals."
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(muted);

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(12));
        textPanel.add(description);

        JButton startButton = createButton("Start New Analysis");
        startButton.addActionListener(e -> openUpload());

        panel.add(textPanel, BorderLayout.CENTER);
        panel.add(startButton, BorderLayout.EAST);

        return panel;
    }

    private JPanel createStatsPanel() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 18, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));

        panel.add(createStatCard(
                "Resumes Analysed",
                "0",
                "Your analysis history"
        ));

        panel.add(createStatCard(
                "Average Resume Score",
                "0/100",
                "Your average score"
        ));

        panel.add(createStatCard(
                "Skills To Improve",
                "0",
                "Based on your analysis"
        ));

        return panel;
    }

    private JPanel createStatCard(
            String title,
            String value,
            String note
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(muted);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setForeground(white);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 27));

        JLabel noteLabel = new JLabel(note);
        noteLabel.setForeground(muted);
        noteLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(noteLabel);

        return card;
    }

    private JPanel createActionPanel() {

        JPanel panel = new JPanel(new GridLayout(1, 2, 18, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));

        JPanel uploadCard = createActionCard(
                "Analyse Your Resume",
                "Upload your resume to receive feedback and suggestions.",
                "Upload Resume"
        );

        JPanel improveCard = createActionCard(
                "Improve Your Resume",
                "Discover ways to improve your skills and resume content.",
                "Get Started"
        );

        panel.add(uploadCard);
        panel.add(improveCard);

        return panel;
    }

    private JPanel createActionCard(
            String title,
            String description,
            String buttonText
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        heading.setForeground(white);

        JLabel info = new JLabel(description);
        info.setFont(new Font("SansSerif", Font.PLAIN, 12));
        info.setForeground(muted);

        JButton button = createButton(buttonText);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(e -> openUpload());

        card.add(heading);
        card.add(Box.createVerticalStrut(8));
        card.add(info);
        card.add(Box.createVerticalStrut(15));
        card.add(button);

        return card;
    }

    private JPanel createRecentPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(cardColor);
        panel.setBorder(new EmptyBorder(22, 25, 22, 25));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JLabel heading = new JLabel("Recent Activity");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        heading.setForeground(white);

        JLabel message = new JLabel(
                "No resume analysis yet. Start by uploading your first resume."
        );
        message.setFont(new Font("SansSerif", Font.PLAIN, 13));
        message.setForeground(muted);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(message, BorderLayout.CENTER);

        return panel;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(white);
        button.setBackground(blue);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 18, 12, 18));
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

    private void openUpload() {
        new UploadFrame();
        dispose();
    }

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            UserSession.logout();
            new LoginFrame();
            dispose();
        }
    }
}
