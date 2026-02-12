package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * ExcelUtils class for reading test data from Excel files
 */
public class ExcelUtils {
    
    private Workbook workbook;
    private Sheet sheet;
    
    /**
     * Constructor to load Excel file
     * @param filePath Path to Excel file
     * @param sheetName Name of the sheet to read
     */
    public ExcelUtils(String filePath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file");
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Excel file: " + filePath, e);
        }
    }
    
    /**
     * Get total number of rows (excluding header)
     * @return Number of rows
     */
    public int getRowCount() {
        return sheet.getLastRowNum();
    }
    
    /**
     * Get total number of columns
     * @return Number of columns
     */
    public int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }
    
    /**
     * Get cell data as String
     * @param rowNum Row number (0-based index)
     * @param colNum Column number (0-based index)
     * @return Cell data as String
     */
    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) {
                return "";
            }
            
            Cell cell = row.getCell(colNum);
            if (cell == null) {
                return "";
            }
            
            // Handle different cell types
            switch (cell.getCellType()) {
                case STRING:
                    return cell.getStringCellValue();
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return cell.getDateCellValue().toString();
                    } else {
                        return String.valueOf((long) cell.getNumericCellValue());
                    }
                case BOOLEAN:
                    return String.valueOf(cell.getBooleanCellValue());
                case FORMULA:
                    return cell.getCellFormula();
                default:
                    return "";
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading cell data at row " + rowNum + ", column " + colNum, e);
        }
    }
    
    /**
     * Get all test data as list of maps (key = column header, value = cell data)
     * @return List of test data maps
     */
    public List<Map<String, String>> getAllData() {
        List<Map<String, String>> allData = new ArrayList<>();
        
        // Get headers from first row
        Row headerRow = sheet.getRow(0);
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            headers.add(cell.getStringCellValue());
        }
        
        // Read data rows
        for (int i = 1; i <= getRowCount(); i++) {
            Map<String, String> dataMap = new LinkedHashMap<>();
            for (int j = 0; j < headers.size(); j++) {
                dataMap.put(headers.get(j), getCellData(i, j));
            }
            allData.add(dataMap);
        }
        
        return allData;
    }
    
    /**
     * Close the workbook
     */
    public void close() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing Excel file: " + e.getMessage());
        }
    }
}
