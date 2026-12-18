
package airestume.services;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FeedbackReportService {

    private static final float PAGE_MARGIN = 50;
    private static final float FONT_SIZE = 11;
    private static final float LINE_HEIGHT = 17;

    public void generateReport(
            File outputFile,
            int overallScore,
            int skillsScore,
            int experienceScore,
            int formattingScore,
            String feedback
    ) throws IOException {

        if (outputFile == null) {
            throw new IllegalArgumentException("Output file cannot be null.");
        }

        try (PDDocument document = new PDDocument()) {

            PDType1Font regularFont =
                    new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            PDType1Font boldFont =
                    new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);

            List<String> lines = new ArrayList<>();

            lines.add("AI RESUME FEEDBACK REPORT");
            lines.add("----------------------------------------");
            lines.add("");
            lines.add("RESUME SCORES");
            lines.add("Overall Score: " + overallScore + " / 100");
            lines.add("Skills Score: " + skillsScore + " / 100");
            lines.add("Experience Score: " + experienceScore + " / 100");
            lines.add("Formatting Score: " + formattingScore + " / 100");
            lines.add("");
            lines.add("DETAILED ANALYSIS");
            lines.add("----------------------------------------");
            lines.add("");

            if (feedback != null && !feedback.trim().isEmpty()) {
                String[] feedbackLines = feedback.split("\\R");

                for (String line : feedbackLines) {
                    lines.addAll(wrapText(line, 90));
                }
            } else {
                lines.add("No additional feedback is available.");
            }

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDPageContentStream content =
                    new PDPageContentStream(document, page);

            float y = page.getMediaBox().getHeight() - PAGE_MARGIN;

            content.beginText();
            content.setFont(boldFont, 16);
            content.newLineAtOffset(PAGE_MARGIN, y);
            content.showText("AI RESUME FEEDBACK REPORT");
            content.endText();

            y -= 35;

            for (int i = 1; i < lines.size(); i++) {

                String line = cleanText(lines.get(i));

                if (y < PAGE_MARGIN + LINE_HEIGHT) {
                    content.close();

                    page = new PDPage(PDRectangle.A4);
                    document.addPage(page);

                    content = new PDPageContentStream(document, page);
                    y = page.getMediaBox().getHeight() - PAGE_MARGIN;
                }

                boolean heading = line.equals("RESUME SCORES")
                        || line.equals("DETAILED ANALYSIS");

                content.beginText();

                if (heading) {
                    content.setFont(boldFont, 13);
                } else {
                    content.setFont(regularFont, FONT_SIZE);
                }

                content.newLineAtOffset(PAGE_MARGIN, y);
                content.showText(line);
                content.endText();

                y -= LINE_HEIGHT;
            }

            content.close();

            document.save(outputFile);
        }
    }

    private List<String> wrapText(String text, int maxLength) {

        List<String> result = new ArrayList<>();

        if (text == null || text.trim().isEmpty()) {
            result.add("");
            return result;
        }

        String[] words = text.trim().split("\\s+");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {

            if (currentLine.length() + word.length() + 1 > maxLength
                    && currentLine.length() > 0) {

                result.add(currentLine.toString());
                currentLine.setLength(0);
            }

            if (currentLine.length() > 0) {
                currentLine.append(" ");
            }

            currentLine.append(word);
        }

        if (currentLine.length() > 0) {
            result.add(currentLine.toString());
        }

        return result;
    }

    private String cleanText(String text) {

        if (text == null) {
            return "";
        }

        // Standard PDF fonts support a limited character set.
        return text.replaceAll("[^\\x20-\\x7E]", " ");
    }
}

