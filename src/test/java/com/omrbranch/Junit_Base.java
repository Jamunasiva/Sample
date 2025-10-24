package com.omrbranch;

import java.awt.Component;
import java.awt.TextArea;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_Base {
	static WebDriver driver;

	@BeforeClass
	public static void beforeClass() {

		driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}

	@AfterClass

	public static void afterClass() {

		driver.quit();
	}

	@Before
	public void beforeMethod() throws IOException {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
		File desfile = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Screenshot\\befscr.png");
		FileUtils.copyFile(scrfile, desfile);

	}

	@After

	public void afterMethod() throws IOException {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
		File desfile = new File("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Screenshot\\aftscr.png");
		FileUtils.copyFile(scrfile, desfile);

	}

	@Test

	public void Login() {
		WebElement txtEmailid = driver.findElement(By.id("email"));
		txtEmailid.sendKeys("jamunasiva12@gmail.com");

		String name = txtEmailid.getDomProperty("value");
		Assert.assertEquals("Verify User Name", "jamunasiva12@gmail.com", name);

		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Chennai@20");

		String pass = txtPassword.getDomProperty("value");
		Assert.assertEquals("verify passWord", "Chennai@20", pass);

		WebElement btnLogin = driver.findElement(By.xpath("//button[text()='Login']"));
		btnLogin.click();

		WebElement welCome = driver.findElement(By.xpath("//a[contains(text(),'Welcome ')]"));
		String text = welCome.getText();
		Boolean contains = text.contains("Welcome JAMUNA");
		Assert.assertTrue("Verfiy contains", contains);
		System.out.println("Welcome JAMUNA");

	}





}
