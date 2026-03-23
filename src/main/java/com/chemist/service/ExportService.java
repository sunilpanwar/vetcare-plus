package com.chemist.service;

import com.chemist.model.Medicine;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Service for exporting medicine data to Excel and PDF formats
 */
@Service
public class ExportService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    /**
     * Export medicines to Excel format
     */
    public byte[] exportToExcel(List<Medicine> medicines) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Medicines");

            // Create header style
            CellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Barcode", "Name", "Manufacturer", "Category", "MRP", "Buying Price", 
                              "Selling Price", "GST %", "Quantity", "Mfg Date", "Expiry Date", "Status"};
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Create data rows
            int rowNum = 1;
            CellStyle dateStyle = workbook.createCellStyle();
            CreationHelper createHelper = workbook.getCreationHelper();
            dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-MMM-yyyy"));

            for (Medicine medicine : medicines) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(medicine.getBarcode());
                row.createCell(1).setCellValue(medicine.getName());
                row.createCell(2).setCellValue(medicine.getManufacturer() != null ? medicine.getManufacturer() : "");
                row.createCell(3).setCellValue(medicine.getCategory() != null ? medicine.getCategory() : "");
                row.createCell(4).setCellValue(medicine.getMrp().doubleValue());
                row.createCell(5).setCellValue(medicine.getBuyingPrice().doubleValue());
                row.createCell(6).setCellValue(medicine.getSellingPrice().doubleValue());
                row.createCell(7).setCellValue(medicine.getGstPercentage() != null ? medicine.getGstPercentage().doubleValue() : 0);
                row.createCell(8).setCellValue(medicine.getQuantity());
                row.createCell(9).setCellValue(medicine.getManufacturingDate() != null ? 
                    medicine.getManufacturingDate().format(DATE_FORMATTER) : "");
                row.createCell(10).setCellValue(medicine.getExpiryDate().format(DATE_FORMATTER));
                row.createCell(11).setCellValue(medicine.getExpiryStatus() + " / " + medicine.getStockStatus());
            }

            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    /**
     * Export medicines to PDF format
     */
    public byte[] exportToPdf(List<Medicine> medicines) throws DocumentException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, out);
        
        document.open();

        // Add title
        com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
        Paragraph title = new Paragraph("Medicine Inventory Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        document.add(title);

        // Add generation date
        com.itextpdf.text.Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY);
        Paragraph date = new Paragraph("Generated on: " + java.time.LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss")), dateFont);
        date.setAlignment(Element.ALIGN_RIGHT);
        date.setSpacingAfter(10);
        document.add(date);

        // Create table
        PdfPTable table = new PdfPTable(12);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        // Set column widths
        float[] columnWidths = {1.2f, 2f, 1.5f, 1.2f, 1f, 1f, 1f, 0.8f, 0.8f, 1.2f, 1.2f, 1.5f};
        table.setWidths(columnWidths);

        // Add table headers
        com.itextpdf.text.Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, BaseColor.WHITE);
        String[] headers = {"Barcode", "Name", "Manufacturer", "Category", "MRP", "Buy Price",
                          "Sell Price", "GST%", "Qty", "Mfg Date", "Exp Date", "Status"};
        
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
            cell.setBackgroundColor(BaseColor.DARK_GRAY);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setPadding(5);
            table.addCell(cell);
        }

        // Add data rows
        com.itextpdf.text.Font dataFont = FontFactory.getFont(FontFactory.HELVETICA, 8, BaseColor.BLACK);
        for (Medicine medicine : medicines) {
            table.addCell(new Phrase(medicine.getBarcode(), dataFont));
            table.addCell(new Phrase(medicine.getName(), dataFont));
            table.addCell(new Phrase(medicine.getManufacturer() != null ? medicine.getManufacturer() : "", dataFont));
            table.addCell(new Phrase(medicine.getCategory() != null ? medicine.getCategory() : "", dataFont));
            table.addCell(new Phrase("₹" + medicine.getMrp(), dataFont));
            table.addCell(new Phrase("₹" + medicine.getBuyingPrice(), dataFont));
            table.addCell(new Phrase("₹" + medicine.getSellingPrice(), dataFont));
            table.addCell(new Phrase(medicine.getGstPercentage() != null ? medicine.getGstPercentage().toString() : "0", dataFont));
            table.addCell(new Phrase(medicine.getQuantity().toString(), dataFont));
            table.addCell(new Phrase(medicine.getManufacturingDate() != null ? 
                medicine.getManufacturingDate().format(DATE_FORMATTER) : "", dataFont));
            table.addCell(new Phrase(medicine.getExpiryDate().format(DATE_FORMATTER), dataFont));
            table.addCell(new Phrase(medicine.getExpiryStatus() + " / " + medicine.getStockStatus(), dataFont));
        }

        document.add(table);

        // Add footer
        Paragraph footer = new Paragraph("Total Medicines: " + medicines.size(), dateFont);
        footer.setAlignment(Element.ALIGN_RIGHT);
        footer.setSpacingBefore(10);
        document.add(footer);

        document.close();
        return out.toByteArray();
    }
}