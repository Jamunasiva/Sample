package com.omrbranch;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.google.common.collect.Table.Cell;

public class Day1_login {

	// @SuppressWarnings("resource")
	public static void main(String[] args) throws IOException {
	 //1.  mention the path of excel
		File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\First Day.xlsx");
	 
	// 2. Geo objects / Bytes from file  	
	
	FileInputStream  stream = new FileInputStream(file);
	
	//3. mention the workbook -- > collection of sheet
			
			Workbook workbook =  new XSSFWorkbook(stream);
			
	//4. to get the sheet name
			
			Sheet sheet = workbook.getSheet("Sheet1");
	
	//5. to get the Rows
			
			Row row = sheet.getRow(3);
			
			//String getTitle()
			
			WebElement element = driver.
	//	6. to get the cell
			Cell cell=row.getCell(3);

			//DataFormatter dataFormatter= new DataFormatter();

			System.out.println(cell);
		
				}

		
				

	
	}


//
