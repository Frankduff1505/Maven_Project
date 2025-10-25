package com.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public static Object[][] getExcelData(String filePath, String sheetName) {

		Object[][] data = null;
		try (FileInputStream fin = new FileInputStream(filePath); Workbook book = new XSSFWorkbook(fin)) {
			Sheet sheet = book.getSheet(sheetName);
			int totalRow = sheet.getLastRowNum();
			int totalCell = sheet.getRow(0).getLastCellNum();
			data = new Object[totalRow][totalCell];
			for (int i = 1; i <= totalRow; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < totalCell; j++) {
					Cell cell = row.getCell(j);
					data[i - 1][j] = (cell == null) ? "" : cell.toString();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;

	}

}
