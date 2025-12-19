package com.lms.identityservice.Service.Tenant;


import com.lms.identityservice.BatchProcessing.StudentTemplateColumns;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class ExcelService {

    public ByteArrayInputStream generateStudentTemplate() {
        // Use XSSFWorkbook for .xlsx format
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet(StudentTemplateColumns.SHEET_NAME);
            
            // ### 1. Create Header Style (Optional: make headers bold)
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);
            
            // ### 2. Create Header Row (Row 0)
            Row headerRow = sheet.createRow(0);
            
            // ### 3. Populate Header Cells
            for (int col = 0; col < StudentTemplateColumns.HEADERS.length; col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(StudentTemplateColumns.HEADERS[col]);
                cell.setCellStyle(headerStyle);
            }
            
            // ### 4. Auto-size columns to fit header text (Recommended)
            for (int col = 0; col < StudentTemplateColumns.HEADERS.length; col++) {
                sheet.autoSizeColumn(col);
            }

            // ### 5. Write the Workbook to the Output Stream
            workbook.write(out);
            
            return new ByteArrayInputStream(out.toByteArray());
            
        } catch (IOException e) {
            // Handle the exception appropriately (e.g., log it and throw a runtime exception)
            throw new RuntimeException("Failed to generate Excel template: " + e.getMessage());
        }
    }
}