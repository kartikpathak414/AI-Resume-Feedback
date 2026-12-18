
package airestume;

import airestume.authentication.UserSession;
import airestume.database.AnalysisDAO;
import airestume.database.ResumeDAO;
import airestume.models.Resume;
import airestume.services.ResumeAnalysisServices;
import airestume.services.ResumeAnalysisServices.ResumeAnalysisResult;
import airestume.services.ResumeTextExtractor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

public class AnalysisFrame extends JFrame {

    private final Color background = new Color(10, 17, 38);
    private final Color cardColor = new Color(23, 33, 62);
    private final Color blue = new Color(55, 125, 255);
    private final Color purple = new Color(140, 85, 255);
    private final Color white = Color.WHITE;
    private final Color muted = new Color(180, 192, 215);

    private final Resume resume;

    private final ResumeDAO resumeDAO = new ResumeDAO();
    private final AnalysisDAO analysisDAO = new AnalysisDAO();
    private final ResumeTextExtractor textExtractor =
            new ResumeTextExtractor();
    private final ResumeAnalysisServices analysisService =
            new ResumeAnalysisServices();

    private int resumeId = -1;
    private boolean analysisSaved = false;

    private int overallScore;
    private int skillsScore;
    private int experienceScore;
    private int formattingScore;

    private String savedFeedback = "";
    private String extractedResumeText = "";

    private ResumeAnalysisResult analysisResult;

    private JPanel content;

    public AnalysisFrame() {
        this(null);
    }

    public AnalysisFrame(Resume resume) {

        this.resume = resume;

        setTitle("AI Resume Feedback | Analysis");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(background);

        main.add(createHeader(), BorderLayout.NORTH);

        content = new JPanel();
        content.setBackground(background);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(30, 40, 40, 40));

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(background);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        main.add(scrollPane, BorderLayout.CENTER);

        setContentPane(main);
        setLocationRelativeTo(null);
        setVisible(true);

        if (resume != null && UserSession.isLoggedIn()) {
            loadResumeId();
            analyzeUploadedResume();
        } else {
            showMessageSection(
                    "No resume available",
                    "Please upload a resume to begin analysis."
            );
        }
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

        JLabel subtitle = new JLabel("Resume Analysis Dashboard");
        subtitle.setForeground(muted);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JButton backButton = createButton("Back to Dashboard");

        backButton.addActionListener(e -> {
            new airestume.dashboard.DashBoardFrame();
            dispose();
        });

        header.add(titlePanel, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        return header;
    }

    private void loadResumeId() {

        if (resume.getResumeFile() == null) {
            return;
        }

        resumeId = resumeDAO.getLatestResumeId(
                UserSession.getCurrentUserId(),
                resume.getResumeFile().getName()
        );

        if (resumeId <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Resume ID could not be retrieved. "
                            + "Please upload the resume again.",
                    "Database Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void analyzeUploadedResume() {

        File resumeFile = resume.getResumeFile();

        if (resumeFile == null) {
            showMessageSection(
                    "Resume file missing",
                    "Please upload your resume again."
            );
            return;
        }

        try {

            extractedResumeText = textExtractor.extractText(resumeFile);

            analysisResult = analysisService.analyzeResume(
                    extractedResumeText,
                    resume.getJobRole(),
                    resume.getJobDescription()
            );

            overallScore = analysisResult.getOverallScore();
            skillsScore = analysisResult.getSkillsScore();
            experienceScore = analysisResult.getExperienceScore();

            formattingScore = calculateFormattingScore(
                    extractedResumeText
            );

            displayAnalysis();

        } catch (IOException | IllegalArgumentException ex) {

            showMessageSection(
                    "Resume Analysis Failed",
                    ex.getMessage()
            );

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Analysis Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private int calculateFormattingScore(String text) {

        int score = 0;

        if (text.length() >= 300) {
            score += 25;
        }

        if (text.toLowerCase().contains("email")
                || text.contains("@")) {
            score += 20;
        }

        if (text.toLowerCase().contains("education")) {
            score += 20;
        }

        if (text.toLowerCase().contains("skills")) {
            score += 20;
        }

        if (text.split("\\R").length >= 10) {
            score += 15;
        }

        return Math.min(score, 100);
    }

    private void displayAnalysis() {

        content.removeAll();

        JLabel heading = createSectionHeading("Resume Analysis");
        heading.setFont(new Font("Arial", Font.BOLD, 30));

        content.add(heading);
        content.add(Box.createVerticalStrut(8));

        content.add(createInfoLabel(
                "Analysis based on extracted resume content."
        ));

        content.add(Box.createVerticalStrut(25));
        content.add(createResumeInfoPanel());
        content.add(Box.createVerticalStrut(25));

        content.add(createScoreCards());
        content.add(Box.createVerticalStrut(25));

        content.add(createListPanel(
                "Skills Found",
                analysisResult.getSkills(),
                "No recognised skills were found."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Education",
                analysisResult.getEducation(),
                "No education section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Experience",
                analysisResult.getExperience(),
                "No experience section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Certifications",
                analysisResult.getCertifications(),
                "No certification section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Internships",
                analysisResult.getInternships(),
                "No internship section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Hackathons",
                analysisResult.getHackathons(),
                "No hackathon section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Projects",
                analysisResult.getProjects(),
                "No project section was detected."
        ));

        content.add(Box.createVerticalStrut(20));

        content.add(createListPanel(
                "Improvement Recommendations",
                analysisResult.getRecommendations(),
                "No additional recommendations."
        ));

        content.add(Box.createVerticalStrut(15));

        JLabel note = createInfoLabel(
                "Note: These are rule-based results from resume text, "
                        + "not results from an external AI model. "
                        + "Formatting score is a basic heuristic."
        );
        note.setForeground(new Color(255, 195, 110));
        content.add(note);

        content.add(Box.createVerticalStrut(25));

        JButton saveButton = createButton("Save Analysis");
        saveButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        saveButton.addActionListener(e -> saveAnalysis());

        content.add(saveButton);
        content.add(Box.createVerticalStrut(15));

        JButton feedbackButton = createButton("View Detailed Feedback");
        feedbackButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        feedbackButton.addActionListener(e -> {

            if (!analysisSaved) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please save your analysis first.",
                        "Save Required",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            new FeedbackFrame(
                    overallScore,
                    skillsScore,
                    experienceScore,
                    formattingScore,
                    savedFeedback
            );

            dispose();
        });

        content.add(feedbackButton);

        content.revalidate();
        content.repaint();
    }

    private JPanel createResumeInfoPanel() {

        JPanel panel = createSectionPanel();

        panel.add(createSectionHeading("Uploaded Resume"));
        panel.add(Box.createVerticalStrut(15));

        String fileName = resume.getResumeFile() != null
                ? resume.getResumeFile().getName()
                : "Unknown";

        panel.add(createInfoLabel("Resume File: " + fileName));
        panel.add(Box.createVerticalStrut(10));

        panel.add(createInfoLabel(
                "Target Job Role: " + safeText(resume.getJobRole())
        ));

        panel.add(Box.createVerticalStrut(10));

        panel.add(createInfoLabel(
                "Job Description: "
                        + safeText(resume.getJobDescription())
        ));

        return panel;
    }

    private JPanel createScoreCards() {

        JPanel panel = new JPanel(new GridLayout(1, 5, 12, 12));
        panel.setBackground(background);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(createScoreCard(
                "Overall", overallScore, blue
        ));

        panel.add(createScoreCard(
                "Skills", skillsScore, purple
        ));

        panel.add(createScoreCard(
                "Education", analysisResult.getEducationScore(), blue
        ));

        panel.add(createScoreCard(
                "Experience", experienceScore, purple
        ));

        panel.add(createScoreCard(
                "Formatting", formattingScore, blue
        ));

        return panel;
    }

    private JPanel createScoreCard(
            String heading,
            int score,
            Color accent
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);
        card.setBorder(new EmptyBorder(20, 12, 20, 12));

        JLabel title = new JLabel(heading);
        title.setForeground(muted);
        title.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel value = new JLabel(score + "/100");
        value.setForeground(accent);
        value.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(title);
        card.add(Box.createVerticalStrut(12));
        card.add(value);

        return card;
    }

    private JPanel createListPanel(
            String heading,
            Collection<?> items,
            String emptyMessage
    ) {

        JPanel panel = createSectionPanel();

        panel.add(createSectionHeading(heading));
        panel.add(Box.createVerticalStrut(15));

        if (items == null || items.isEmpty()) {

            panel.add(createInfoLabel(emptyMessage));

        } else {

            for (Object item : items) {

                JLabel label = createInfoLabel("• " + item);
                label.setForeground(new Color(210, 220, 240));

                panel.add(label);
                panel.add(Box.createVerticalStrut(9));
            }
        }

        return panel;
    }

    private void showMessageSection(
            String heading,
            String message
    ) {

        content.removeAll();

        content.add(createSectionHeading(heading));
        content.add(Box.createVerticalStrut(15));
        content.add(createInfoLabel(message));

        content.revalidate();
        content.repaint();
    }

    private void saveAnalysis() {

        if (analysisSaved) {
            JOptionPane.showMessageDialog(
                    this,
                    "This analysis has already been saved.",
                    "Already Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (analysisResult == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "There are no analysis results to save.",
                    "Analysis Missing",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!UserSession.isLoggedIn() || resumeId <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please upload your resume again and log in.",
                    "Resume Not Found",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        savedFeedback = buildFeedbackText();

        boolean saved = analysisDAO.saveAnalysis(
                UserSession.getCurrentUserId(),
                resumeId,
                overallScore,
                skillsScore,
                experienceScore,
                formattingScore,
                savedFeedback
        );

        if (saved) {

            analysisSaved = true;

            JOptionPane.showMessageDialog(
                    this,
                    "Analysis results saved successfully!",
                    "Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save analysis. Check your database connection.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String buildFeedbackText() {

        return "Resume Analysis Results\n\n"
                + "Overall Score: " + overallScore + "/100\n"
                + "Skills Score: " + skillsScore + "/100\n"
                + "Experience Score: " + experienceScore + "/100\n"
                + "Formatting Score: " + formattingScore + "/100\n"
                + "Education Score: "
                + analysisResult.getEducationScore() + "/100\n"
                + "Certification Score: "
                + analysisResult.getCertificationScore() + "/100\n\n"
                + "Skills Found:\n"
                + analysisResult.getSkills() + "\n\n"
                + "Education:\n"
                + analysisResult.getEducation() + "\n\n"
                + "Experience:\n"
                + analysisResult.getExperience() + "\n\n"
                + "Certifications:\n"
                + analysisResult.getCertifications() + "\n\n"
                + "Internships:\n"
                + analysisResult.getInternships() + "\n\n"
                + "Hackathons:\n"
                + analysisResult.getHackathons() + "\n\n"
                + "Projects:\n"
                + analysisResult.getProjects() + "\n\n"
                + "Recommendations:\n"
                + analysisResult.getRecommendations();
    }

    private JPanel createSectionPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(cardColor);
        panel.setBorder(new EmptyBorder(22, 25, 22, 25));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return panel;
    }

    private JLabel createSectionHeading(String text) {

        JLabel heading = new JLabel(text);
        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 21));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        return heading;
    }

    private JLabel createInfoLabel(String text) {

        JLabel label = new JLabel(
                "<html><div style='width:900px;'>"
                        + escapeHtml(text)
                        + "</div></html>"
        );

        label.setForeground(muted);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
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

    private String safeText(String value) {
        return value == null || value.isBlank()
                ? "Not provided"
                : value;
    }

    private String escapeHtml(String value) {

        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
