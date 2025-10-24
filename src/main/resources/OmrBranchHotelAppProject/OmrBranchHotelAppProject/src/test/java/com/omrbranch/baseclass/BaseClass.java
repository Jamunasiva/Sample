package com.omrbranch.baseclass;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;


public class BaseClass {
	public static WebDriver driver;
	public static AndroidDriver driver1;

	public String getProjectPath() {
		String path = System.getProperty("user.dir");
		return path;
	}

	public String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
		Properties properties = new Properties();
		properties.load(new FileInputStream(getProjectPath() + "\\config\\config.properties"));
		Object object = properties.get(key);
		String value = (String) object;
		System.out.println(value);
		return value;
	}

	public Dimension getDimension() {
		Dimension size = driver.manage().window().getSize();
		return size;

	}

	public int findCenterX() {
		int centerX = getDimension().getWidth() / 2;
		return centerX;

	}

	public int findStartY() {
		int startY = (int) (getDimension().getHeight() * 0.80);
		return startY;

	}

	public int findEndY() {
		int endY = (int) (getDimension().getHeight() * 0.20);
		return endY;

	}

	public void swipe() {
		int centerX = findCenterX();
		int startY = findStartY();
		int endY = findEndY();

		// 1. Create the Object for PointerInput Class
		PointerInput pointerInput = new PointerInput(Kind.TOUCH, "finger1");

		// 2. Create tehe Object for sequence Class
		Sequence sequence = new Sequence(pointerInput, 1);

		// 1. Move to start position
		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(0), Origin.viewport(), centerX, startY));

		// 2. Down-->Press
		sequence.addAction(pointerInput.createPointerDown(MouseButton.LEFT.asArg()));

		// 3. Move to end position
		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(1), Origin.viewport(), centerX, endY));

		// 4. Up--->Release
		sequence.addAction(pointerInput.createPointerUp(MouseButton.LEFT.asArg()));

		List<Sequence> asList = Arrays.asList(sequence);

		// perform--->RemoteWebDriver Classs
		RemoteWebDriver remoteWebDriver = (RemoteWebDriver) driver;
		remoteWebDriver.perform(asList);

	}

	public void swipeToElement(By by) {
		List<WebElement> elements = findElements(by);
		while (elements.size() == 0) {
			swipe();
			elements = findElements(by);

		}

	}

	public void launchApp(String platformName,  String platformVersion, String appPackage,
			String appActivity,String deviceName, String automationName) {
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		capabilities.setCapability("appium:platformName", platformName);
		capabilities.setCapability("appium:platformVersion", platformVersion);
		capabilities.setCapability("appium:appPackage", appPackage);
		capabilities.setCapability("appium:appActivity", appActivity);
		capabilities.setCapability("appium:deviceName", deviceName);
		capabilities.setCapability("appium:automationName", automationName);

		driver = new AppiumDriver(capabilities);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

	}

	public WebElement findElement(By by) {
		WebElement element = driver.findElement(by);
		return element;
	}

	public List<WebElement> findElements(By by) {
		List<WebElement> elements = driver.findElements(by);
		return elements;
	}

	public void elementSendKeys(WebElement element, String data) {
		element.sendKeys(data);
	}

	public void elementClick(WebElement element) {
		element.click();
	}
	
	public String elementGetText(WebElement element) {
		
		return element.getText();

		
	}

	public void selectDropDownOption(List<WebElement> elements, String expOption) {
		for (WebElement webElement : elements) {
			String text = webElement.getText();
			if (expOption.equals(text)) {
				elementClick(webElement);

			}

		}
	}
		
		public void switchToWebview() {
			Set<String> contextHandles = driver1.getContextHandles();
		    System.out.println(contextHandles);
			driver1.context("WEBVIEW_com.omr_branch");

		}
		
		
		public void switchToNavtiveView() {
			driver1.context("NATIVE_APP");

			
		}
		public  void visibilityOfElement(WebElement element) {

			WebDriverWait driverwait=new WebDriverWait(driver,Duration.ofSeconds(60));
			
			driverwait.until(ExpectedConditions.visibilityOf(element));
		}
		public  boolean checkIsDisplayed(WebElement element) {
			
			visibilityOfElement(element);

	    	boolean displayed = element.isDisplayed();
	    	
	    	return displayed;
		}

		public  boolean checkIsEnabled(WebElement element) {
			
			visibilityOfElement(element);

			 boolean enabled = element.isEnabled();
			 
			 return enabled;
			 
		}

		
		public void sendkeysEnter(WebElement element,String text) {
	        
			visibilityOfElement(element);
			
			if(checkIsEnabled(element) && checkIsDisplayed(element)) {
				
			element.sendKeys(text,Keys.ENTER);
			
			}	
		}
		
		public void alert() {

			Alert al = driver.switchTo().alert();
			al.accept();
		}
		
	}






