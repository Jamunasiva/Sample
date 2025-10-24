package com.omrbranch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Day4_HomeWork {
public static void main(String[] args) throws IOException {
	File file = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\Day4WH.xlsx");

	FileInputStream fileInputStream = new FileInputStream(file);
	
	Workbook workbook = new XSSFWorkbook(fileInputStream);
	
	Sheet sheet = workbook.getSheet("Sheet1") ;
	
	Row row = sheet.getRow(2);
	
	Cell cell = row.getCell(2);
	
	//1. Get the cell data as string
	
	DataFormatter dataFormatter = new DataFormatter();
	
	String value = dataFormatter.formatCellValue(cell);
    
	System.out.println(value);
	
	  }
	

	

}
