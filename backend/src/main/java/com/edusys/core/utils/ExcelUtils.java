package com.edusys.core.utils;

import com.edusys.modules.students.dto.request.StudentRequest;
import com.edusys.modules.students.dto.response.StudentResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class ExcelUtils {

    public byte[] exportStudents(List<StudentResponse> students) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Students");

            // Header row
            Row headerRow = sheet.createRow(0);
            String[] columns = {"MSSV", "Họ và Tên", "Giới tính", "Ngày sinh", "Trạng thái"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                
                CellStyle headerStyle = workbook.createCellStyle();
                Font font = workbook.createFont();
                font.setBold(true);
                headerStyle.setFont(font);
                cell.setCellStyle(headerStyle);
            }

            // Data rows
            int rowIdx = 1;
            for (StudentResponse student : students) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(student.getCode());
                row.createCell(1).setCellValue(student.getFullName());
                row.createCell(2).setCellValue(student.getGender());
                row.createCell(3).setCellValue(student.getDateOfBirth() != null ? student.getDateOfBirth().toString() : "");
                row.createCell(4).setCellValue(student.getStatus());
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public List<StudentRequest> importStudents(InputStream is) throws IOException {
        List<StudentRequest> requests = new ArrayList<>();
        try (Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            // Skip header
            if (rows.hasNext()) rows.next();

            while (rows.hasNext()) {
                Row currentRow = rows.next();
                
                // Basic validation for empty row
                if (currentRow.getCell(0) == null) continue;

                StudentRequest request = new StudentRequest();
                request.setCode(getCellValueAsString(currentRow.getCell(0)));
                request.setFullName(getCellValueAsString(currentRow.getCell(1)));
                request.setGender(getCellValueAsString(currentRow.getCell(2)));
                
                // Handle Date
                Cell dateCell = currentRow.getCell(3);
                if (dateCell != null) {
                    if (dateCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dateCell)) {
                        request.setDateOfBirth(dateCell.getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                    } else {
                        try {
                            request.setDateOfBirth(LocalDate.parse(getCellValueAsString(dateCell)));
                        } catch (Exception e) {
                            // Leave as null if cannot parse
                        }
                    }
                }
                
                request.setStatus(getCellValueAsString(currentRow.getCell(4)));
                if (request.getStatus() == null || request.getStatus().isEmpty()) {
                    request.setStatus("ACTIVE");
                }

                requests.add(request);
            }
        }
        return requests;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            default: return "";
        }
    }
}
