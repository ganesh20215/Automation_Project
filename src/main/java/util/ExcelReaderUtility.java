package util;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReaderUtility {

    public static Object[][] readExcelData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getPhysicalNumberOfRows();
            Row firstRow = sheet.getRow(0);
            int colCount = (firstRow != null) ? firstRow.getPhysicalNumberOfCells() : 0;

            List<Object[]> dataList = new ArrayList<>();

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null || row.getCell(0) == null || row.getCell(0).toString().trim().isEmpty()) {
                    continue; // Skip empty or invalid rows
                }

                Object[] rowData = new Object[colCount];
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    rowData[j] = (cell != null && !cell.toString().trim().isEmpty())
                            ? cell.toString().trim()
                            : null;
                }
                dataList.add(rowData);
            }

            return dataList.toArray(new Object[0][0]);
        } catch (Exception e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }
}
