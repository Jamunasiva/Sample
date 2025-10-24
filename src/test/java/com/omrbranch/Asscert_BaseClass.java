package com.omrbranch;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

public class Asscert_BaseClass extends Baseclass {


@BeforeClass

	public static void login() {

browserLaunch();
enterApplnUrl("https://www.omrbranch.com/");
maximizeWindow();
implicitWait();
	}

@AfterClass

public static void afterClass() {
	
	driver.quit();
	
}

@Before

	 public void beforeMethod() {

}


@After

public void afterMethod() 	{
	
}

@Test

public void login1() throws IOException, InterruptedException {

WebElement txtEmId = findLocatorById("email");
elementSendKeys(txtEmId,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 0));

WebElement txtPassW=findLocatorById("pass");
elementSendKeys(txtPassW,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 1));

WebElement btnLogin = findLocatorByXpath("//button[text()='Login']");
elementClick(btnLogin);

WebElement xpath = findLocatorByXpath("//a[contains(text(),'Welcome ')]");
getApplnTitle();
System.out.println(getApplnTitle());

Assert.assertEquals("Verify Value", "Welcome JAMUNA", "Welcome JAMUNA");

waits();
}


@Test

public void search() throws IOException {
	
	WebElement search = findLocatorById("search");
	 elementSendKeysEnter(search, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 2));
	
	 WebElement btnClick = findLocatorByXpath("//button[@data-testid='searchbtn']");
	 elementClick(btnClick);
	
	 WebElement cartselect = findLocatorByXpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']");
	 elementClick(cartselect) ;
	 
	 WebElement addCart = findLocatorById("cart-23");
	 elementClick(addCart);
		
	 
	 Assert.assertEquals("Verify Value", "Nuts", "Nuts");
}
	
}
	
