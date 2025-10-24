package com.omrbranch.pom;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.omrbranch.Baseclass;

public class Sample extends Baseclass {
	
	static WebDriver driver;

	@BeforeClass
	public static void beforeClass() {

		
	}

	@AfterClass
	public static void afterClass() {
//		driver.quit();
	}

	@Test
	public void CreateOrderId() throws IOException {
		LoginPage loginPage = new LoginPage();
		loginPage.login(getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 0),getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 1));
		
		
	}
	

}
