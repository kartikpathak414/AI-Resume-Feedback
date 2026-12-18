
package airestume;

import airestume.dashboard.DashBoardFrame;
import airestume.services.FeedbackReportService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class FeedbackFrame extends JFrame {

    private final Color background = new Color(10, 17, 38);
    private final Color cardColor = new Color(23, 33, 62);
    private final Color blue = new Color(55, 125, 255);
    private final Color purple = new Color(140, 85, 255);
    private final Color white = Color.WHITE;
    private final Color muted = new Color(180, 192, 215);
    private final Color green = new Color(65, 205, 145);
    private final Color orange = new Color(255, 170, 75);

    private final int overallScore;
    private final int skillsScore;
    private final int experienceScore;
    private final int formattingScore;

    private final String feedback;

    private final FeedbackReportService reportService =
            new FeedbackReportService();

    public FeedbackFrame(
            int overallScore,
            int skillsScore,
            int experienceScore,
            int formattingScore,
            String feedback
    ) {
        this.overallScore = overallScore;
        this.skillsScore = skillsScore;
        this.experienceScore = experienceScore;
        this.formattingScore = formattingScore;

        this.feedback = (feedback == null || feedback.trim().isEmpty())
                ? "No additional feedback is available."
                : feedback;

        setTitle("AI Resume Feedback | Detailed Feedback");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background);

        main.add(createHeader(), BorderLayout.NORTH);
        main.add(createMainContent(), BorderLayout.CENTER);

        setContentPane(main);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(17, 27, 52));
        header.setBorder(new EmptyBorder(18, 35, 18, 35));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("AI RESUME FEEDBACK");
        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JLabel subtitle = new JLabel("Detailed Feedback Report");
        subtitle.setForeground(muted);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JButton dashboardButton = createButton("Dashboard");

        dashboardButton.addActionListener(e -> {
            new DashBoardFrame();
            dispose();
        });

        header.add(titlePanel, BorderLayout.WEST);
        header.add(dashboardButton, BorderLayout.EAST);

        return header;
    }

    private JScrollPane createMainContent() {

        JPanel content = new JPanel();
        content.setBackground(background);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(30, 40, 40, 40));

        JLabel heading = new JLabel("Detailed Resume Feedback");
        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "Review your resume analysis and download your report."
        );
        description.setForeground(muted);
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(heading);
        content.add(Box.createVerticalStrut(8));
        content.add(description);
        content.add(Box.createVerticalStrut(25));

        content.add(createOverallSummary());
        content.add(Box.createVerticalStrut(22));

        content.add(createScoreCard());
        content.add(Box.createVerticalStrut(22));

        content.add(createActualFeedbackCard());
        content.add(Box.createVerticalStrut(22));

        content.add(createImprovementCard());
        content.add(Box.createVerticalStrut(25));

        content.add(createActionPanel());

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(background);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        return scrollPane;
    }

    private JPanel createOverallSummary() {

        JPanel panel = createCard();

        JLabel title = new JLabel("Overall Resume Assessment");
        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JLabel score = new JLabel(overallScore + " / 100");
        score.setForeground(blue);
        score.setFont(new Font("Arial", Font.BOLD, 36));

        JLabel status = new JLabel(getScoreStatus());
        status.setForeground(getScoreColor());
        status.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel message = new JLabel(
                "Your score is based on the resume analysis results."
        );
        message.setForeground(muted);
        message.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(title);
        panel.add(Box.createVerticalStrut(15));
        panel.add(score);
        panel.add(Box.createVerticalStrut(5));
        panel.add(status);
        panel.add(Box.createVerticalStrut(12));
        panel.add(message);

        return panel;
    }

    private JPanel createScoreCard() {

        JPanel panel = createCard();

        JLabel heading = new JLabel("Category Scores");
        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(18));

        panel.add(createScoreRow("Skills", skillsScore, blue));
        panel.add(Box.createVerticalStrut(15));

        panel.add(createScoreRow("Experience", experienceScore, purple));
        panel.add(Box.createVerticalStrut(15));

        panel.add(createScoreRow("Formatting", formattingScore, green));

        return panel;
    }

    private JPanel createScoreRow(String name, int score, Color color) {

        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel label = new JLabel(name);
        label.setForeground(muted);
        label.setFont(new Font("Arial", Font.BOLD, 14));

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(Math.max(0, Math.min(100, score)));
        progress.setStringPainted(true);
        progress.setString(score + " / 100");
        progress.setForeground(color);
        progress.setBackground(background);

        row.add(label, BorderLayout.WEST);
        row.add(progress, BorderLayout.CENTER);

        return row;
    }

    private JPanel createActualFeedbackCard() {

        JPanel panel = createCard();

        JLabel heading = new JLabel("Actual Resume Analysis");
        heading.setForeground(blue);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(15));

        JTextArea feedbackArea = new JTextArea(feedback);
        feedbackArea.setEditable(false);
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setOpaque(false);
        feedbackArea.setForeground(muted);
        feedbackArea.setFont(new Font("Arial", Font.PLAIN, 14));
        feedbackArea.setCaretPosition(0);
        feedbackArea.setFocusable(false);
        feedbackArea.setBorder(new EmptyBorder(5, 2, 5, 2));

        panel.add(feedbackArea);

        return panel;
    }

    private JPanel createImprovementCard() {

        JPanel panel = createCard();

        JLabel heading = new JLabel("General Improvement Tips");
        heading.setForeground(orange);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(15));

        addBullet(panel, "Use measurable achievements wherever possible.");
        addBullet(panel, "Keep project descriptions clear and specific.");
        addBullet(panel, "Use consistent headings and spacing.");
        addBullet(panel, "Tailor your resume to the target job description.");
        addBullet(panel, "Include relevant certifications only if completed.");

        return panel;
    }

    private void addBullet(JPanel panel, String text) {

        JLabel label = new JLabel(
                "<html><div style='width: 850px;'>"
                        + "&#8226; " + escapeHtml(text)
                        + "</div></html>"
        );

        label.setForeground(muted);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(10));
    }

    private JPanel createActionPanel() {

        JPanel actionPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 5)
        );

        actionPanel.setOpaque(false);
        actionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton exportButton = createButton("Export PDF Report");
        JButton newAnalysisButton = createButton("New Resume Analysis");
        JButton dashboardButton = createSecondaryButton("Back to Dashboard");

        exportButton.addActionListener(e -> exportPDF());

        newAnalysisButton.addActionListener(e -> {
            new UploadFrame();
            dispose();
        });

        dashboardButton.addActionListener(e -> {
            new DashBoardFrame();
            dispose();
        });

        actionPanel.add(exportButton);
        actionPanel.add(newAnalysisButton);
        actionPanel.add(dashboardButton);

        return actionPanel;
    }

    private void exportPDF() {

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Save Resume Feedback Report");
        fileChooser.setSelectedFile(
                new File("Resume_Feedback_Report.pdf")
        );

        int result = fileChooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = fileChooser.getSelectedFile();

        String path = selectedFile.getAbsolutePath();

        if (!path.toLowerCase().endsWith(".pdf")) {
            selectedFile = new File(path + ".pdf");
        }

        if (selectedFile.exists()) {

            int overwrite = JOptionPane.showConfirmDialog(
                    this,
                    "This file already exists. Do you want to replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION
            );

            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {

            reportService.generateReport(
                    selectedFile,
                    overallScore,
                    skillsScore,
                    experienceScore,
                    formattingScore,
                    feedback
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Your PDF report was saved successfully:\n"
                            + selectedFile.getAbsolutePath(),
                    "PDF Export Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to generate the PDF report:\n" + ex.getMessage(),
                    "PDF Export Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }

    private String getScoreStatus() {

        if (overallScore >= 85) {
            return "Excellent Resume";
        } else if (overallScore >= 70) {
            return "Good Resume";
        } else if (overallScore >= 50) {
            return "Needs Improvement";
        }

        return "Needs Significant Improvement";
    }

    private Color getScoreColor() {

        if (overallScore >= 70) {
            return green;
        } else if (overallScore >= 50) {
            return orange;
        }

        return new Color(255, 100, 100);
    }

    private String escapeHtml(String text) {

        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    private JPanel createCard() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(cardColor);
        panel.setBorder(new EmptyBorder(22, 25, 22, 25));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        return panel;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setForeground(white);
        button.setBackground(blue);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JButton createSecondaryButton(String text) {

        JButton button = new JButton(text);
        button.setForeground(white);
        button.setBackground(purple);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }
}
