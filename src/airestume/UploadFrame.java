
package airestume;

import airestume.authentication.UserSession;
import airestume.database.ResumeDAO;
import airestume.models.Resume;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class UploadFrame extends JFrame {

    private final Color background = new Color(10, 17, 38);
    private final Color cardColor = new Color(23, 33, 62);
    private final Color blue = new Color(55, 125, 255);
    private final Color purple = new Color(140, 85, 255);
    private final Color white = Color.WHITE;
    private final Color muted = new Color(180, 192, 215);

    private final ResumeDAO resumeDAO = new ResumeDAO();

    private JTextField fileField;
    private JTextField jobRoleField;
    private JTextArea jobDescriptionArea;

    private File selectedFile;

    public UploadFrame() {

        setTitle("AI Resume Feedback | Upload Resume");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        if (!UserSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please log in before uploading a resume.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            new airestume.authentication.LoginFrame();
            dispose();
            return;
        }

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
        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel("AI RESUME FEEDBACK");
        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JLabel subtitle = new JLabel("Upload Your Resume");
        subtitle.setForeground(muted);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JButton dashboardButton =
                createSecondaryButton("Dashboard");

        dashboardButton.addActionListener(e -> {
            new airestume.dashboard.DashBoardFrame();
            dispose();
        });

        header.add(titlePanel, BorderLayout.WEST);
        header.add(dashboardButton, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainContent() {

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(background);

        JPanel card = new JPanel();
        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );
        card.setBackground(cardColor);
        card.setBorder(new EmptyBorder(35, 40, 35, 40));
        card.setPreferredSize(new Dimension(650, 650));

        JLabel heading =
                new JLabel("Start Your Resume Analysis");

        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "Upload your resume and provide your target job details."
        );

        description.setForeground(muted);
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(10));
        card.add(description);
        card.add(Box.createVerticalStrut(30));

        card.add(createLabel("Upload Resume"));

        JPanel uploadPanel = new JPanel(
                new BorderLayout(10, 0)
        );

        uploadPanel.setOpaque(false);
        uploadPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );
        uploadPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        fileField = new JTextField("No file selected");
        fileField.setEditable(false);
        fileField.setBackground(new Color(12, 23, 47));
        fileField.setForeground(white);
        fileField.setFont(new Font("Arial", Font.PLAIN, 13));
        fileField.setBorder(
                new EmptyBorder(12, 12, 12, 12)
        );

        JButton browseButton = createButton("Browse");
        browseButton.addActionListener(e -> chooseFile());

        uploadPanel.add(fileField, BorderLayout.CENTER);
        uploadPanel.add(browseButton, BorderLayout.EAST);

        card.add(uploadPanel);
        card.add(Box.createVerticalStrut(15));

        JLabel supported = new JLabel(
                "Supported formats: PDF and DOCX"
        );

        supported.setForeground(muted);
        supported.setFont(new Font("Arial", Font.PLAIN, 12));

        card.add(supported);
        card.add(Box.createVerticalStrut(25));

        card.add(createLabel("Target Job Role"));

        jobRoleField = createTextField(
                "Example: Java Developer"
        );

        card.add(jobRoleField);
        card.add(Box.createVerticalStrut(25));

        card.add(createLabel("Job Description"));

        jobDescriptionArea = new JTextArea(5, 30);
        jobDescriptionArea.setLineWrap(true);
        jobDescriptionArea.setWrapStyleWord(true);
        jobDescriptionArea.setBackground(new Color(12, 23, 47));
        jobDescriptionArea.setForeground(white);
        jobDescriptionArea.setCaretColor(white);
        jobDescriptionArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );
        jobDescriptionArea.setBorder(
                new EmptyBorder(12, 12, 12, 12)
        );

        JScrollPane descriptionScroll =
                new JScrollPane(jobDescriptionArea);

        descriptionScroll.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        descriptionScroll.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 125)
        );

        descriptionScroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(55, 75, 115)
                )
        );

        card.add(descriptionScroll);
        card.add(Box.createVerticalStrut(30));

        JButton analyzeButton =
                createButton("Analyze My Resume");

        analyzeButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        analyzeButton.addActionListener(
                e -> analyzeResume()
        );

        card.add(analyzeButton);
        card.add(Box.createVerticalStrut(15));

        JButton backButton =
                createSecondaryButton("Back to Dashboard");

        backButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        backButton.addActionListener(e -> {
            new airestume.dashboard.DashBoardFrame();
            dispose();
        });

        card.add(backButton);

        wrapper.add(card);

        return wrapper;
    }

    private void chooseFile() {

        JFileChooser chooser = new JFileChooser();

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "Resume Files (PDF, DOCX)",
                        "pdf",
                        "docx"
                );

        chooser.setFileFilter(filter);
        chooser.setAcceptAllFileFilterUsed(false);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            String fileName = file.getName().toLowerCase();

            if (!fileName.endsWith(".pdf")
                    && !fileName.endsWith(".docx")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a PDF or DOCX file.",
                        "Invalid File",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (!file.isFile() || !file.canRead()) {

                JOptionPane.showMessageDialog(
                        this,
                        "The selected file cannot be read.",
                        "File Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            selectedFile = file;
            fileField.setText(selectedFile.getName());
        }
    }

    private void analyzeResume() {

        if (!UserSession.isLoggedIn()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your login session has expired. Please log in again.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            new airestume.authentication.LoginFrame();
            dispose();
            return;
        }

        if (selectedFile == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please upload your resume first.",
                    "Resume Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String jobRole = jobRoleField.getText().trim();
        String jobDescription =
                jobDescriptionArea.getText().trim();

        if (jobRole.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your target job role.",
                    "Job Role Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Resume resume = new Resume(
                selectedFile,
                jobRole,
                jobDescription
        );

        int userId = UserSession.getCurrentUserId();

        boolean saved = resumeDAO.saveResume(
                userId,
                resume
        );

        if (!saved) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save your resume details. "
                            + "Please check your database connection and try again.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Resume details saved successfully!",
                "Upload Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        new AnalysisFrame(resume);
        dispose();
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(white);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JTextField createTextField(String placeholder) {

        JTextField field = new JTextField();

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        field.setBackground(new Color(12, 23, 47));
        field.setForeground(white);
        field.setCaretColor(white);
        field.setFont(new Font("Arial", Font.PLAIN, 14));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(55, 75, 115)
                        ),
                        new EmptyBorder(10, 12, 10, 12)
                )
        );

        field.setToolTipText(placeholder);

        return field;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setForeground(white);
        button.setBackground(blue);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(
                new EmptyBorder(13, 20, 13, 20)
        );
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private JButton createSecondaryButton(String text) {

        JButton button = new JButton(text);

        button.setForeground(white);
        button.setBackground(purple);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
                new EmptyBorder(12, 18, 12, 18)
        );
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }
}
