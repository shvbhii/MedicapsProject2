package com.testing.assignment9.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    public List<String> getExcelData(String filePath) {
        List<String> dataList = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null && row.getCell(0) != null) {
                    dataList.add(row.getCell(0).toString());
                }
            }
            workbook.close();
        } catch (Exception e) {
            System.out.println("Excel Error: " + e.getMessage());
        }
        return dataList;
    }
}