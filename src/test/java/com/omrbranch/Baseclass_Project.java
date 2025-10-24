package com.omrbranch;

import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Baseclass_Project extends Baseclass{
	
	WebDriver driver;
	JavascriptExecutor executor;
	Select select;
	TakesScreenshot screenshot;
	Alert alert;
	Actions actions;	

	
	public void createOrderID() throws IOException, Throwable {
		
//1. launch the browser
		
		browserLaunch();
		enterApplnUrl("https://www.omrbranch.com/");
		maximizeWindow();	

// 2. get Login
				//WebElement txtLogin= driver.findElement(By.id("email"));
				//txtLogin.sendKeys("jamunasiva12@gmail.com");
				//WebElement txtPassword = driver.findElement(By.id("pass"));
				//txtPassword.sendC:\Users\HP\eclipse-workspaceJamuna\SampleMaven\Excel Workbook\OrderDetails.xlsxKeys("Chennai@20");
				
	WebElement texMailId = findLocatorById("email");
		elementSendKeys(texMailId,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx()","Sheet1", 1 , 1));
		
		
		//, getApplnTitle())
		getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx()","Sheet1", 1 , 1);
		waits();	
		
				// driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		WebElement clickLogin = findLocatorByXpath("//button[text()='Login']");
		clickLogin.click();
		
				//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		  
		implicitWait();
		
//3. Print the TextUserName
				//WebElement titleText =driver.findElement(By.xpath("//a[contains(text(),'Welcome ')]"));
				//String title=titleText.getText();
				//System.out.println(title);
						
		WebElement titleText = findLocatorByXpath("//a[contains(text(),'Welcome ')]");
		elementGetText(titleText);
	
				
//4. Search the Product		
				//driver.findElement(By.id("search")).sendKeys("Nuts");
		
		WebElement searchNuts = findLocatorById(("search"));
		elementSendKeys(searchNuts,"Nuts");
		
		
			//Thread.sleep(3000);
//4. Search the Product Selection
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			//driver.findElement(By.xpath("//button[@data-testid='searchbtn']")).click();
		
		implicitWait();
		WebElement clickSearch = findLocatorByXpath("//button[@data-testid='searchbtn']");
		clickSearch.click();
				
		
//5. Select the Product to the Cart
				//driver.findElement(By.xpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']")).click();	
				//driver.findElement(By.id("cart-23")).click();
					
		WebElement clickProduct= findLocatorByXpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']");
		clickProduct.click();
				
//6. Add the Product
			
				//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				//driver.findElement(By.xpath(null))
				//Thread.sleep(3000);
				//WebElement gotoCart=driver.findElement(By.xpath("//a[contains(text(),'Go To Cart')]"));
				//gotoCart.click();
			
		implicitWait();
		WebElement gotoCart = findLocatorByXpath("//a[contains(text(),'Go To Cart')]");
		gotoCart.click();
				
		
//7.text Print	
				//Thread.sleep(3000);
				//WebElement txtPrint =driver.findElement(By.xpath("//h5[@class='font35 font-weight-bold color11 text-center pageTitle']"));
				//String txtString= txtPrint.getText();
				//System.out.println(txtString);
		implicitWait();
		WebElement printMycart = findLocatorByXpath("//h5[@class='font35 font-weight-bold color11 text-center pageTitle']");
		elementGetText(printMycart);	
		
//8.Add Address
				//WebElement addAddress=driver.findElement(By.xpath("//div[@class='diffAddres addAddress d-flex justify-content-center align-items-center mb-md-0 mb-2']"));
				//addAddress.click();
				//Thread.sleep(3000);
				//WebElement addHome= driver.findElement(By.id("address_type"));
				//Select select = new Select(addHome);
				//select.selectByValue("Home");
				//WebElement addFirname = driver.findElement(By.xpath("//input[@name='first_name']"));
				//addFirname.sendKeys("Jamuna");
				//WebElement lasName=driver.findElement(By.xpath("//input[@placeholder='Last name*']"));
				//lasName.sendKeys("Sivakumar");
				
		WebElement addAddress = findLocatorByXpath("//div[@class='diffAddres addAddress d-flex justify-content-center align-items-center mb-md-0 mb-2']");
		addAddress.click();
		wait();
		WebElement addHome = findLocatorById("address_type");
		selectOptionByValue(addHome,"Home");
		
		WebElement addFirName = findLocatorByXpath("//input[@name='first_name']");
		getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx()","Sheet1", 1, 2);
		
		
		
		
		
	//	WebElement conMob = driver.findElement(By.xpath("//input[@name='mobile']"));
		//				conMob.sendKeys("7708097128");
				
				
				
			//	WebElement houNo = driver.findElement(By.xpath("//input[@name='apartment']"));
				
			//	houNo.sendKeys("Shivanivas");
				
				
				//WebElement addr = driver.findElement(By.xpath("//input[@name='address']"));
				//addr.sendKeys("Plot No.882, 16th Cross Street, 4th Main Road, Sai Ganesh Nagar, Pallikaranai");
				
				
				//WebElement coun = driver.findElement(By.xpath("//select[@name='country']"));
				//coun.sendKeys("India");
						
				//WebElement state = driver.findElement(By.xpath("//select[@class='form-control height50 state']"));
			
				//Select select2 =new Select(state);
				//select2.selectByVisibleText("Tamil Nadu");
				
				
				//WebElement city=driver.findElement(By.xpath("//select[@class='form-control height50 city']"));
				//Select select3 = new Select(city);
				//select3.selectByVisibleText("Pallikaranai");
				
				//WebElement pinCode=driver.findElement(By.xpath("//input[@name='zipcode']"));
				//pinCode.sendKeys("600100");
				
				//WebElement save=driver.findElement(By.xpath("//button[@class='saveAddress font18 fontSemiBold colorWhite bgTheme radius50 borderNone px-5 py-2 hover1']"));
				//save.click();
				
				
				//Thread.sleep(3000);
				//WebElement card = driver.findElement(By.xpath("//select[@id='payment_type']"));
				
				//Thread.sleep(3000);
				
				//Select select4 = new Select(card);
			//	select4.selectByVisibleText("Debit Card");
				
				
				//Thread.sleep(3000);
				//WebElement  visaSel = driver.findElement(By.xpath("//label[text()=' Visa ']"));
				//visaSel.click();
				
				//Thread.sleep(3000);
			 //driver.findElement(By.xpath("//input[@placeholder='Card Number']")).sendKeys("5555555555552222");
			 
			 
			 //WebElement selectMon = driver.findElement(By.xpath("//select[@id='month']"));
			 
			 //Select select5 = new Select(selectMon);
			 //select5.selectByValue("April");
			 
			 //Thread.sleep(3000);
			
			// WebElement seleYear=driver.findElement(By.xpath("//select[@name='year']"));
			 
			 //Select select6 = new Select(seleYear);
			 
			 //select6.selectByIndex(6);
			 
			 
			 //driver.findElement(By.xpath("//input[@placeholder='CVV']")).sendKeys("123");
			 
			 //driver.findElement(By.xpath("//button[@id='placeOrder']")).click();
			 
			 
			 	//WebElement txtLogin1= driver.findElement(By.id("email"));
				//txtLogin1.sendKeys("jamunasiva12@gmail.com");
				
				//WebElement txtPassword1 = driver.findElement(By.id("pass"));
				//txtPassword1.sendKeys("Chennai@20");
				
			// 	driver.findElement(By.xpath("//button[text()='Login']")).click();
			 	 
			 //	WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
			 	
			 	//WebElement clickmyAccount = driver.findElement(By.xpath("//a[contains(text(),'Welcome')]"));
			 	//clickmyAccount.click();
			 	
			 	//WebElement myAccount=driver.findElement(By.xpath("//a[contains(text(),'My Account')]"));
			 	//myAccount.click();
			 	
			 	//Thread.sleep(3000);
			 	
			 	//WebElement selOrder = driver.findElement(By.id("v-pills-orders-tab"));
			 	//selOrder.click();
			 	
			 	//Thread.sleep(3000);
			 	
			 	
			 	//WebElement myOrder=driver.findElement(By.xpath("//p[@data-testid='order_no1']"));
			 	//String string=myOrder.getText();
			 	//System.out.println(string);
			 	
			 		
						
				

	}
}
