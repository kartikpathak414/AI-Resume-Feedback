
package airestume.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ProfileAnalysisPanel extends JPanel {

    private final Color PRIMARY = new Color(79, 70, 229);
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color TEXT = new Color(31, 41, 55);
    private final Color SECONDARY = new Color(107, 114, 128);
    private final Color BORDER = new Color(229, 231, 235);

    private JPanel detailsPanel;
    private JLabel detailsTitle;
    private JTextArea detailsArea;

    public ProfileAnalysisPanel() {

        setLayout(new BorderLayout(10, 15));
        setBackground(BACKGROUND);

        setBorder(
                BorderFactory.createEmptyBorder(15, 0, 15, 0)
        );

        // Main heading
        JLabel heading = new JLabel(
                "PROFILE & ACHIEVEMENT ANALYSIS"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(TEXT);

        add(heading, BorderLayout.NORTH);

        // Main content container
        JPanel mainContent = new JPanel();

        mainContent.setLayout(
                new BoxLayout(mainContent, BoxLayout.Y_AXIS)
        );

        mainContent.setBackground(BACKGROUND);

        // Achievement cards
        JPanel cardsPanel = new JPanel(
                new GridLayout(2, 2, 15, 15)
        );

        cardsPanel.setBackground(BACKGROUND);

        cardsPanel.add(createCard(
                "CERTIFICATIONS",
                "3 Found",
                "Relevant professional certificates",
                "CERTIFICATIONS",
                "1. Java Programming Certificate\n"
                        + "2. Database Management Certificate\n"
                        + "3. Python Programming Certificate"
        ));

        cardsPanel.add(createCard(
                "INTERNSHIPS",
                "2 Found",
                "Practical work experience",
                "INTERNSHIPS",
                "1. Java Developer Intern\n"
                        + "2. Web Development Intern"
        ));

        cardsPanel.add(createCard(
                "ONLINE COURSES",
                "4 Found",
                "Technical and professional courses",
                "ONLINE COURSES",
                "1. Java Programming\n"
                        + "2. Data Structures and Algorithms\n"
                        + "3. SQL Fundamentals\n"
                        + "4. Web Development"
        ));

        cardsPanel.add(createCard(
                "HACKATHONS",
                "2 Found",
                "Participation and achievements",
                "HACKATHONS",
                "1. Smart India Hackathon\n"
                        + "2. College Innovation Hackathon"
        ));

        mainContent.add(cardsPanel);
        mainContent.add(Box.createVerticalStrut(18));

        // Details panel
        detailsPanel = new JPanel(new BorderLayout(10, 10));

        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(15, 18, 15, 18)
                )
        );

        detailsTitle = new JLabel("ACHIEVEMENT DETAILS");

        detailsTitle.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        detailsTitle.setForeground(PRIMARY);

        detailsArea = new JTextArea(
                "Click any achievement card above to view its details."
        );

        detailsArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        detailsArea.setForeground(TEXT);
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setBackground(Color.WHITE);

        detailsArea.setRows(5);

        JScrollPane detailsScroll = new JScrollPane(detailsArea);

        detailsScroll.setBorder(null);

        detailsPanel.add(detailsTitle, BorderLayout.NORTH);
        detailsPanel.add(detailsScroll, BorderLayout.CENTER);

        mainContent.add(detailsPanel);

        add(mainContent, BorderLayout.CENTER);
    }

    // Creates an interactive achievement card
    private JPanel createCard(
            String title,
            String count,
            String description,
            String detailHeading,
            String details
    ) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(18, 18, 18, 18)
                )
        );

        card.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        titleLabel.setForeground(SECONDARY);

        JLabel countLabel = new JLabel(count);

        countLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        countLabel.setForeground(PRIMARY);

        JLabel descriptionLabel = new JLabel(description);

        descriptionLabel.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        descriptionLabel.setForeground(SECONDARY);

        JLabel clickLabel = new JLabel("Click to view details");

        clickLabel.setFont(
                new Font("Arial", Font.ITALIC, 11)
        );

        clickLabel.setForeground(PRIMARY);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(countLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(descriptionLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(clickLabel);

        // Card click event
        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                showDetails(detailHeading, details);
            }

            @Override
            public void mouseEntered(MouseEvent e) {

                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(PRIMARY, 2),
                                BorderFactory.createEmptyBorder(17, 17, 17, 17)
                        )
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {

                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(BORDER),
                                BorderFactory.createEmptyBorder(18, 18, 18, 18)
                        )
                );
            }
        });

        return card;
    }

    // Displays details inside the same window
    private void showDetails(String heading, String details) {

        detailsTitle.setText(heading + " DETAILS");

        detailsArea.setText(details);

        detailsArea.setCaretPosition(0);
    }
}


