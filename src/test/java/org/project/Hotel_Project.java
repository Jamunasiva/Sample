package org.project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.omrbranch.Baseclass;

public class Hotel_Project extends Baseclass{
	
	public static void main(String[] args) {
	
		enterApplnUrl("https://www.omrbranch.com/");
		maximizeWindow();
		driver(By.id("email"));
		txtLogin.sendKeys("jamunasiva12@gmail.com");
		
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Gfsplc@20");
		
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement titletext = driver.findElement(By.xpath("//a[contains(text(),'Welcome ')]"));
			String title = titletext.getText();
			System.out.println(title);
	
		WebElement selectState =driver.findElement(By.name("state"));
		selectState.click();
		Select select = new Select(selectState);
		select.selectByVisibleText("Tamil Nadu");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement selectCity = driver.findElement(By.xpath("//span[@title='Select City *']"));
		selectCity.click();
		WebElement selectChennai=driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		Select sl =new Select(selectChennai);
		selectChennai.click();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		selectChennai.sendKeys("Chennai");
		selectChennai.click();
		
		Web
		
		//WebElement selectChennailist=driver.findElement(By.xpath("//span[@title='Chennai']"));
				
		
	//	WebElement selectRoom = driver.findElement(By.id("tawk-message-preview"));
		public void clickSearchButton1() {
			WebElement switchToFrameElement;
			switchFrameByElement(switchToFrameElement);
			elementClick(btnSearch);
			switchChildWindow();
			}

}
