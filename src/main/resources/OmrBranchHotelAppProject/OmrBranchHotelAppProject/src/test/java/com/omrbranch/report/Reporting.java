package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting {

	public static void generateJvmReport(String JsonFile) {
		
		String path = System.getProperty("user.dir");
		
		File file=new File(path+"\\target");
		
		Configuration config=new Configuration(file,"Cucumber" );
		
		config.addClassifications("Browser name", "Chrome");
		
		config.addClassifications("Browser version", "144");

		config.addClassifications("os", "Windows10");
		
		config.addClassifications("Sprint", "34");
		
		List<String>jsonFiles=new ArrayList<>();
		
		jsonFiles.add(JsonFile);
		
		ReportBuilder builder=new ReportBuilder(jsonFiles, config);
		
		builder.generateReports();
		
		}
	
	
}





