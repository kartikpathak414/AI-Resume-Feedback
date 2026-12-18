
package airestume.services;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ResumeTextExtractor {

    public String extractText(File file) throws IOException {

        if (file == null || !file.exists() || !file.isFile()) {
            throw new IOException("Invalid resume file.");
        }

        String fileName = file.getName().toLowerCase();

        String text;

        if (fileName.endsWith(".pdf")) {
            text = extractPdfText(file);
        } else if (fileName.endsWith(".docx")) {
            text = extractDocxText(file);
        } else {
            throw new IOException("Only PDF and DOCX files are supported.");
        }

        if (text == null || text.isBlank()) {
            throw new IOException("No readable text found in the resume.");
        }

        return text.trim();
    }

    private String extractPdfText(File file) throws IOException {

        try (PDDocument document = Loader.loadPDF(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setSortByPosition(true);
            return stripper.getText(document);
        }
    }

    private String extractDocxText(File file) throws IOException {

        StringBuilder text = new StringBuilder();

        try (FileInputStream input = new FileInputStream(file);
             XWPFDocument document = new XWPFDocument(input)) {

            for (XWPFParagraph paragraph : document.getParagraphs()) {
                if (!paragraph.getText().isBlank()) {
                    text.append(paragraph.getText()).append("\n");
                }
            }

            for (XWPFTable table : document.getTables()) {
                for (XWPFTableRow row : table.getRows()) {
                    for (XWPFTableCell cell : row.getTableCells()) {
                        text.append(cell.getText()).append(" ");
                    }
                    text.append("\n");
                }
            }
        }

        return text.toString();
    }
}
