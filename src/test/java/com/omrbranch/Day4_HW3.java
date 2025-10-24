package com.omrbranch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.RowId;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Day4_HW3 {
	public static void main(String[] args) throws IOException {
		File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\Day4WH.xlsx"); 
		
		FileInputStream fileInputStream = new FileInputStream(file);
				
				Workbook workbook = new XSSFWorkbook(fileInputStream);
				
				Sheet sheet = workbook.getSheet("Sheet1");
				Row row = sheet.getRow(3);
				
				Cell cell = row.getCell(0);
				
				//1. get the cell data as String
				DataFormatter dataFormatter =new DataFormatter();
				String value = dataFormatter.formatCellValue(cell);
				
				//2. Verify cell data is equal to 
				if (value.equals("John")) {
				
				//3. if yes, update cell data phyci
					
					cell.setCellValue("Jamuna");
					
					System.out.println(cell);
					
						
					
				}
				
				
				
				//4. save
				
				FileOutputStream fileOutputStream = new FileOutputStream(file);
				
				//Write in work book
				
				workbook.write(fileOutputStream);
				System.out.println("Done........");
				
				
				
				
				
				
	
	}

}
