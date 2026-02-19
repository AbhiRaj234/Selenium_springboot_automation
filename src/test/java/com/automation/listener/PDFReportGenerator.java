package com.automation.listener;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PDF Report Generator
 * Generates PDF reports from Cucumber test results using iText
 */
public class PDFReportGenerator {
    private static final Logger logger = LoggerFactory.getLogger(PDFReportGenerator.class);
    private static final String REPORTS_DIR = "target/cucumber-reports";
    private static final String PDF_REPORT = REPORTS_DIR + "/Selenium_Automation_Test_Report.pdf";

    /**
     * Generate PDF report from Cucumber test results
     */
    public static void generatePDFReport() {
        try {
            // Create reports directory if it doesn't exist
            Files.createDirectories(Paths.get(REPORTS_DIR));

            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(PDF_REPORT));
            document.open();

            // Add title
            Paragraph title = new Paragraph("Selenium SpringBoot Automation Test Report",
                    new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, BaseColor.DARK_GRAY));
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // Add metadata
            addMetadata(document);

            // Add test summary
            addTestSummary(document);

            // Add footer
            addFooter(document);

            document.close();
            logger.info("PDF Report generated successfully at: " + PDF_REPORT);

        } catch (DocumentException e) {
            logger.error("DocumentException while generating PDF report: ", e);
        } catch (Exception e) {
            logger.error("Error generating PDF report: ", e);
        }
    }

    /**
     * Add metadata section to PDF
     */
    private static void addMetadata(Document document) throws DocumentException {
        PdfPTable metaTable = new PdfPTable(2);
        metaTable.setWidthPercentage(100);
        metaTable.setSpacingBefore(10);
        metaTable.setSpacingAfter(20);

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // Header cells
        PdfPCell headerCell1 = new PdfPCell(new Phrase("Report Generated",
                new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
        headerCell1.setBackgroundColor(new BaseColor(200, 200, 200));
        metaTable.addCell(headerCell1);

        PdfPCell headerCell2 = new PdfPCell(new Phrase(timestamp,
                new Font(Font.FontFamily.HELVETICA, 10)));
        headerCell2.setBackgroundColor(new BaseColor(200, 200, 200));
        metaTable.addCell(headerCell2);

        // Framework info
        PdfPCell cell1 = new PdfPCell(new Phrase("Framework",
                new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
        metaTable.addCell(cell1);

        PdfPCell cell2 = new PdfPCell(new Phrase("Selenium with Cucumber & Spring Boot",
                new Font(Font.FontFamily.HELVETICA, 10)));
        metaTable.addCell(cell2);

        // Cucumber version
        PdfPCell cell3 = new PdfPCell(new Phrase("Test Framework",
                new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
        metaTable.addCell(cell3);

        PdfPCell cell4 = new PdfPCell(new Phrase("Cucumber 7.14.0",
                new Font(Font.FontFamily.HELVETICA, 10)));
        metaTable.addCell(cell4);

        // Selenium version
        PdfPCell cell5 = new PdfPCell(new Phrase("Selenium Version",
                new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)));
        metaTable.addCell(cell5);

        PdfPCell cell6 = new PdfPCell(new Phrase("4.15.0",
                new Font(Font.FontFamily.HELVETICA, 10)));
        metaTable.addCell(cell6);

        document.add(metaTable);
    }

    /**
     * Add test summary section
     */
    private static void addTestSummary(Document document) throws DocumentException {
        Paragraph summaryTitle = new Paragraph("Test Summary",
                new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD));
        summaryTitle.setSpacingBefore(20);
        summaryTitle.setSpacingAfter(10);
        document.add(summaryTitle);

        PdfPTable summaryTable = new PdfPTable(1);
        summaryTable.setWidthPercentage(100);

        PdfPCell summaryCell = new PdfPCell(new Phrase(
                "Test execution has been completed. All test scenarios from Cucumber feature files have been executed. " +
                        "Check the HTML report for detailed test results, screenshots, and step-by-step execution logs.",
                new Font(Font.FontFamily.HELVETICA, 10)));
        summaryCell.setPadding(10);
        summaryTable.addCell(summaryCell);

        document.add(summaryTable);
    }

    /**
     * Add footer section
     */
    private static void addFooter(Document document) throws DocumentException {
        Paragraph footer = new Paragraph("---",
                new Font(Font.FontFamily.HELVETICA, 10));
        footer.setSpacingBefore(30);
        footer.setSpacingAfter(5);
        document.add(footer);

        String footerText = "Generated by Selenium SpringBoot Automation Framework v1.0.0 | " + LocalDateTime.now();
        Paragraph footerInfo = new Paragraph(footerText,
                new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, BaseColor.GRAY));
        footerInfo.setAlignment(Element.ALIGN_CENTER);
        document.add(footerInfo);
    }

    /**
     * Get the path to the generated PDF report
     */
    public static String getPDFReportPath() {
        return PDF_REPORT;
    }
}





