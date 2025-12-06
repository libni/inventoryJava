package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class ExportService {

    @Autowired
    private ProductService productService;

    @Autowired
    private ReportService reportService;

    public byte[] exportProductsToPdf() throws IOException {
        List<Product> products = productService.getAllProducts();
        Map<String, Object> summary = reportService.getInventorySummary();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Title
        document.add(new Paragraph("Reporte de Inventario").setFontSize(20).setMarginBottom(20));

        // Summary
        document.add(new Paragraph("Resumen General:").setFontSize(14).setMarginBottom(10));
        document.add(new Paragraph("Total de Productos: " + summary.get("totalProducts")));
        document.add(new Paragraph("Valor Total del Inventario: $" +
            String.format("%.2f", summary.get("totalValue"))));
        document.add(new Paragraph("Productos con Stock Bajo: " + summary.get("lowStockProducts")));
        document.add(new Paragraph("\n").setMarginBottom(20));

        // Products table
        Table table = new Table(6);
        table.addHeaderCell("ID");
        table.addHeaderCell("Nombre");
        table.addHeaderCell("Categoría");
        table.addHeaderCell("Proveedor");
        table.addHeaderCell("Precio");
        table.addHeaderCell("Stock");

        for (Product product : products) {
            table.addCell(String.valueOf(product.getId()));
            table.addCell(product.getName());
            table.addCell(product.getCategory() != null ? product.getCategory().getName() : "");
            table.addCell(product.getSupplier() != null ? product.getSupplier().getName() : "");
            table.addCell("$" + String.format("%.2f", product.getPrice()));
            table.addCell(String.valueOf(product.getStockQuantity()));
        }

        document.add(table);
        document.close();

        return baos.toByteArray();
    }

    public byte[] exportProductsToExcel() throws IOException {
        List<Product> products = productService.getAllProducts();
        Map<String, Object> summary = reportService.getInventorySummary();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Inventario");

        // Summary section
        Row summaryRow1 = sheet.createRow(0);
        summaryRow1.createCell(0).setCellValue("Resumen de Inventario");

        Row summaryRow2 = sheet.createRow(1);
        summaryRow2.createCell(0).setCellValue("Total Productos:");
        summaryRow2.createCell(1).setCellValue((Integer) summary.get("totalProducts"));

        Row summaryRow3 = sheet.createRow(2);
        summaryRow3.createCell(0).setCellValue("Valor Total:");
        summaryRow3.createCell(1).setCellValue((Double) summary.get("totalValue"));

        Row summaryRow4 = sheet.createRow(3);
        summaryRow4.createCell(0).setCellValue("Productos Stock Bajo:");
        summaryRow4.createCell(1).setCellValue((Integer) summary.get("lowStockProducts"));

        // Empty row
        sheet.createRow(4);

        // Header row
        Row headerRow = sheet.createRow(5);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Nombre");
        headerRow.createCell(2).setCellValue("Categoría");
        headerRow.createCell(3).setCellValue("Proveedor");
        headerRow.createCell(4).setCellValue("Precio");
        headerRow.createCell(5).setCellValue("Stock");

        // Data rows
        int rowNum = 6;
        for (Product product : products) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(product.getId());
            row.createCell(1).setCellValue(product.getName());
            row.createCell(2).setCellValue(product.getCategory() != null ? product.getCategory().getName() : "");
            row.createCell(3).setCellValue(product.getSupplier() != null ? product.getSupplier().getName() : "");
            row.createCell(4).setCellValue(product.getPrice().doubleValue());
            row.createCell(5).setCellValue(product.getStockQuantity());
        }

        // Auto-size columns
        for (int i = 0; i < 6; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();

        return baos.toByteArray();
    }

    public String exportProductsToCsv() {
        List<Product> products = productService.getAllProducts();
        StringBuilder csv = new StringBuilder();

        // CSV header
        csv.append("ID,Nombre,Categoría,Proveedor,Precio,Stock\n");

        // CSV data
        for (Product product : products) {
            csv.append(product.getId()).append(",");
            csv.append("\"").append(product.getName()).append("\",");
            csv.append("\"").append(product.getCategory() != null ? product.getCategory().getName() : "").append("\",");
            csv.append("\"").append(product.getSupplier() != null ? product.getSupplier().getName() : "").append("\",");
            csv.append(product.getPrice()).append(",");
            csv.append(product.getStockQuantity()).append("\n");
        }

        return csv.toString();
    }
}