package com.omrbranch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Day4_InsertValue {
	public static void main(String[] args) throws IOException {

		File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\InsertValue.xlsx"); 
		
				
				Workbook workbook = new XSSFWorkbook();
				
				Sheet sheet = workbook.createSheet("Sheet1");
				
				//1. Get the Row
				
				Row row = sheet.createRow(15);
				
				// 2. create cell
				
				Cell cell = row.createCell(6);
				
				//insert Value
				
		        cell.setCellValue("Greens Tech");
		
		//save the file
		        
		        FileOutputStream fileOutputStream = new FileOutputStream(file);
		        
		        // write in work book
		        
		        workbook.write(fileOutputStream);
		        
		        System.out.println("done.....");
		
	}

}
