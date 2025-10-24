package com.omrbranch.pom;

import org.junit.BeforeClass;
import org.junit.Test;

import com.omrbranch.Baseclass;

import junit.framework.Assert;


public class Exam_Sample extends Baseclass{
	
	@BeforeClass
	public static void browserSetUp() {
		browserLaunch();
		enterApplnUrl("http://omrbranch.com");
		maximizeWindow();
	}
	
@Test
public void verifyLogin() {
LoginPage loginPage = new LoginPage();
loginPage.login("jamunasiva12@gmail.com","Gfsplc@20");
SearchProductPage searchPage=new SearchProductPage();
String actualMsg = searchPage.getLoginMessageText();
Assert.assertEquals("Welcome to Greens Technology OMR", actualMsg);


}}
