package com.omrbranch;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Task3 {
	@SuppressWarnings("resource")
	public static void main(String[] args) throws IOException {

		File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\Day1.xlsx");

		FileInputStream stream = new FileInputStream(file);

		Workbook workbook = new XSSFWorkbook(stream);

		Sheet sheet = workbook.getSheet("Sheet1");

		for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {

			Row row = sheet.getRow(i);

			for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
				Cell cell = row.getCell(j);
				// System.out.println(cell);

				DataFormatter dataformatter = new DataFormatter();

				String value = dataformatter.formatCellValue(cell);

				System.out.println(value);

			}

		}
	}

}
