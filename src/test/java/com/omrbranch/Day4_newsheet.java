package com.omrbranch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Day4_newsheet {

	public static void main(String[] args) throws IOException {
		
File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\Day1.xlsx"); 
		
FileInputStream fileInputStream = new FileInputStream(file);
		
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		
		Sheet sheet = workbook.getSheet("Sheet1");
		
		Row row = sheet.getRow(3);
		
		Cell cell= row.getCell(2);
		
		//1. Get the cell data as String
		
		DataFormatter dataFormatter = new DataFormatter();
		
		String value = dataFormatter.formatCellValue(cell);
		
		//2. Verify cell data is equal to Siva
		if(value.equals("Sivakumar"));{
			
			//3. If yes, update cell data to Jamuna
		
	 cell.setCellValue("Jamuna");
	 
		}
		
	//4. Save -- object to file -- File out stream class
		
		FileOutputStream fileOutputStream = new FileOutputStream(file);
		 
		//Write in workbook
		
		workbook.write(fileOutputStream);
		
		System.out.println("Done..............");
		
	
	
}
}
