package com.omrbranch;

	import java.io.File;
	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;
	import java.time.Duration;
	import java.util.ArrayList;
	import java.util.List;
	import java.util.Set;
	import org.apache.commons.io.FileUtils;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.jspecify.annotations.Nullable;
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.Keys;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
	
	public class OrderNuts_Baseclass extends Baseclass{
	
	WebDriver driver;
	JavascriptExecutor executor;
	Select select;
	TakesScreenshot screenshot;
	Alert alert;
	Actions actions;
	
	public void createorderId() throws IOException, InterruptedException {
		
//1.Browser Launch
		
			//WebDriver driver = new ChromeDriver();
		
		
	browserLaunch();
		
			//driver.get("https://omrbranch.com/");
	
	enterApplnUrl("https://omrbranch.com/");
		
			//driver.manage().window().maximize();
	maximizeWindow();
		
	
	//2.Get Login 
		
				//WebElement txtEmId = driver.findElement(By.id("email"));
		 WebElement txtEmId = findLocatorById("email");
		 
				//txtEmId.sendKeys("jamunasiva12@gmail.com");
		
		elementSendKeys(txtEmId,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 0));
		
			//WebElement txtPassword = driver.findElement(By.id("pass"));
			//WebElement txtPassWord = findLocatorById("pass");
		 
		 
			//txtPassword.sendKeys("Chennai@20");
		
		 WebElement txtPassW=findLocatorById("pass");
		 elementSendKeys(txtPassW,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 1));
		
		 	// driver.findElement(By.xpath("//button[text()='Login']")).click();
		 
		 WebElement btnLogin = findLocatorByXpath("//button[text()='Login']");
		 elementClick(btnLogin);
		 
		 
	//3.Print the textUsername
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	     waits();
		
		//WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Welcome ')]"));
		
	     WebElement xpath = findLocatorByXpath("//a[contains(text(),'Welcome ')]");
		
		//String title = element.getText();
		getApplnTitle();
		System.out.println(getApplnTitle());
		
		
   //4.To Search the product
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		 waits();
		 
		//driver.findElement(By.id("search")).sendKeys("nuts");
		 WebElement search = findLocatorById("search");
		 elementSendKeysEnter(search, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 2));
		
	    
		 //driver.findElement(By.xpath("//button[@data-testid='searchbtn']")).click();
		 WebElement btnClick = findLocatorByXpath("//button[@data-testid='searchbtn']");
		 elementClick(btnClick);
	    
   //5.To select the  product
	    
	   // driver.findElement(By.xpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']")).click();
		WebElement cartselect = findLocatorByXpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']");
		elementClick(cartselect) ;
		
		 
		//driver.findElement(By.id("cart-23")).click();
		WebElement addCart = findLocatorById("cart-23");
		elementClick(addCart);
		
		
//6.Product added to the cart
	
		//Thread.sleep(3000);
		waits();
		
		//WebElement goTocart = driver.findElement(By.xpath("//a[@class='hover1']"));
		//goTocart.click();
		WebElement goToCart = findLocatorByXpath("//a[@class='hover1']");
		elementClick(goToCart);
		
		//Thread.sleep(3000);
		waits();
		
		//WebElement txtprint = driver.findElement(By.xpath("//h5[text()='My Cart']"));
		WebElement txtPrint = findLocatorByXpath("//h5[text()='My Cart']");
		
	//String text = txtprint.getText();
		elementGetText(txtPrint);
		
		System.out.println(elementGetText(txtPrint));
		
		// WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        // WebElement gotocart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='hover1']")));
        //gotocart.click();
         
    //7.Add address Details
		
		//WebElement addaddress = driver.findElement(By.xpath("//div[@data-toggle='modal']"));
		//addaddress.click();
		WebElement addAddress = findLocatorByXpath("//div[@data-toggle='modal']");
		elementClick(addAddress);
		
		 
		//Thread.sleep(3000);
		waits();
		
		 
		//WebElement addtype = driver.findElement(By.id("address_type"));
		WebElement addType = findLocatorById("address_type");
		
		//Select select = new Select(addtype);
		//select.selectByValue("Home");
		selectOptionByValue(addType, "Home");
		
		//WebElement txtfirst = driver.findElement(By.xpath("//input[@placeholder='First name*']"));
		//txtfirst.sendKeys("Jamuna") ;
		WebElement txtFirst = findLocatorByXpath("//input[@placeholder='First name*']");
		elementSendKeys(txtFirst,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 3));
		
		
		//WebElement txtlast = driver.findElement(By.xpath("//input[@placeholder='Last name*']"));
		//txtlast.sendKeys("Sivakumar");
		WebElement txtLast = findLocatorByXpath("//input[@placeholder='Last name*']");
		elementSendKeys(txtLast,getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 4));
		
		
		//WebElement contactno = driver.findElement(By.xpath("//input[@placeholder='Contact No*']"));
		//contactno.sendKeys("7708097128");
		WebElement contactNo = findLocatorByXpath("//input[@placeholder='Contact No*']");
		elementSendKeys(contactNo, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 5));
		
		
		//driver.findElement(By.xpath("//input[@placeholder='House No*']")).sendKeys("Plot no.882");
		WebElement houseNo = findLocatorByXpath("//input[@placeholder='House No*']");
		elementSendKeys(houseNo, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 6));
		
		//driver.findElement(By.xpath("//input[@placeholder='Address*']")).sendKeys("Sai Ganesh Nagar, Pallikaranai");
		WebElement address = findLocatorByXpath("//input[@placeholder='Address*']");
		elementSendKeys(address, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 7));
		
		
		//WebElement selectState = driver.findElement(By.xpath("//select[@name='state']"));
		WebElement selectState = findLocatorByXpath("//select[@name='state']");
		
		waits();
		
		//Select select1 = new Select(selectState);
		//select1.selectByIndex(35);
		selectOptionByIndex(selectState,35);
		
		
		//Thread.sleep(3000);
		waits();
		
		//WebElement selectcity = driver.findElement(By.name("city"));
		WebElement selectCity = findLocatorByName("city");
		
		
		//Select select2 = new Select(selectcity);
		//select2.selectByVisibleText("Chennai");
		selectOptionBytext(selectCity, "Chennai");
		
		//driver.findElement(By.name("zipcode")).sendKeys("600100");
		WebElement pincode = findLocatorByName("zipcode");
		elementSendKeys(pincode, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 8));
		
		//Thread.sleep(3000);
		waits();
		
		//driver.findElement(By.xpath("//button[@class='saveAddress font18 fontSemiBold colorWhite bgTheme radius50 borderNone px-5 py-2 hover1']")).click();
		WebElement saveAddress = findLocatorByXpath("//button[@class='saveAddress font18 fontSemiBold colorWhite bgTheme radius50 borderNone px-5 py-2 hover1']");
		elementClick(saveAddress);
		
		//WebElement printaddress = driver.findElement(By.xpath("//div[@class='diffAddres mb-md-0 mb-2']"));
		//System.out.println(printaddress.getText());
		WebElement printAdress = findLocatorByXpath("//div[@class='diffAddres mb-md-0 mb-2']");
        elementGetText(printAdress);
        System.out.println(elementGetText(printAdress));
		
		//Thread.sleep(3000);
        waits();
        
		
	  //WebElement paymennt = driver.findElement(By.id("payment_type"));
        WebElement payment = findLocatorById("payment_type");
        
	 
	 //Thread.sleep(3000);
        waits();
        
	//  Select select3 = new Select(paymennt);
	 //select3.selectByVisibleText(" Debit Card ");
	 selectOptionBytext(payment, " Debit Card ");
	 
	 //Thread.sleep(3000);
	 waits();
	 
	// WebElement visa = driver.findElement(By.xpath("//label[text()=' Visa ']"));
	 //visa.click();
	 WebElement visaCard = findLocatorByXpath("//label[text()=' Visa ']");
	 elementClick(visaCard);
	 
	 
	 //driver.findElement(By.xpath("//input[@placeholder='Card Number']")).sendKeys("5555555555552222");
	 WebElement cardNo = findLocatorByXpath("//input[@placeholder='Card Number']");
	 elementSendKeys(cardNo, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 9));
	 
	 //WebElement selectmonth = driver.findElement(By.id("month"));
	 WebElement month = findLocatorById("month");
	 
	// Select select4 = new Select(selectmonth);
	// select4.selectByValue("April");
	 selectOptionByValue(month, "May");
	 
	 
	 //WebElement year = driver.findElement(By.id("year"));
	 WebElement year = findLocatorById("year");
	 
	 //Select select5 = new Select(year);
	 //select5.selectByValue("2031");
	 selectOptionByValue(year, "2030");
	 
	 
	 //driver.findElement(By.xpath("//input[@placeholder='CVV']")).sendKeys("777");
	 WebElement cvv = findLocatorByXpath("//input[@placeholder='CVV']");
	 elementSendKeys(cvv, getCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 1, 10));
	 
	 //driver.findElement(By.id("placeOrder")).click();
	 WebElement placeorder = findLocatorById("placeOrder");
	 elementClick(placeorder);
	 
	 implicitWait();
	 //WebElement order = driver.findElement(By.xpath("//div[@class='orderStatus']"));
	 WebElement orderId = findLocatorByXpath("//div[@class='orderStatus']");
	 
	 //System.out.println(order.getText());	
	 elementGetText(orderId);
	 System.out.println(elementGetText(orderId));
	 
	implicitWait();
    WebElement printOrderId = findLocatorByXpath("//p[text()='Order No: ']");
    
    createCellAndSetCellData("C:\\Users\\HP\\eclipse-workspaceJamuna\\SampleMaven\\Excel Workbook\\OrderDetails.xlsx","Sheet1", 3, 0,elementGetText(printOrderId));
    
	 
	 }
	public static void main(String[] args) throws IOException, InterruptedException { 
		
		OrderNuts_Baseclass pro= new OrderNuts_Baseclass()  ;
		 pro.createorderId();
		
		
		
	}
		 
	


}
