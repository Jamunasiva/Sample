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
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass {
	public static WebDriver driver;
	JavascriptExecutor executor;
	Select select;
	TakesScreenshot screenshot;
	Alert alert;
	Actions actions;

	// 1.
	public static void browserLaunch() {
		driver = new ChromeDriver();
	}

	// 2.
	public void browserFirefoxLaunch() {
		driver = new FirefoxDriver();
	}

	// 3.
	public void browserEdgeLaunch() {
		driver = new EdgeDriver();
	}

	// 4.
	public static void enterApplnUrl(String url) {
		driver.get(url);

	}

	// 5.
	public static void maximizeWindow() {
		driver.manage().window().maximize();
	}

	// 6.
	public void elementSendKeys(WebElement element, String data) {
		visibilityOfElement(element);

		if (elementIsDisplayed(element) && elementIsEnabled(element)) {
			element.sendKeys(data);
		}
	}

	// 7.
	public void elementClick(WebElement element) {
		visibilityOfElement(element);
		if (elementIsDisplayed(element) && elementIsEnabled(element)) {
			element.click();
		}
	}

	// 8.
	public void acceptAlert() {
		alert = driver.switchTo().alert();
		alert.accept();
	}

	// 9.
	public void dismissAlert() {
		alert = driver.switchTo().alert();
		alert.dismiss();
	}

	// 10.
	public String elementGetText(WebElement element) {
		String text = null;
		visibilityOfElement(element);
		if (elementIsDisplayed(element)) {
			text = element.getText();
		}
		return text;
	}

	// 11.
	// value--->99%
	public String elementGetDomPropertyValue(WebElement element) {
		String domProperty = null;
		visibilityOfElement(element);
		if (elementIsDisplayed(element)) {
			domProperty = element.getDomProperty("value");
		}
		return domProperty;
	}

	// ?--->1%
	public String elementGetDomPropertyValue(WebElement element, String attributeName) {
		visibilityOfElement(element);
		String domProperty = null;
		if (elementIsDisplayed(element)) {
			domProperty = element.getDomProperty(attributeName);
		}
		return domProperty;
	}

	// 12.
	public void closeWindow() {

		driver.close();

	}
	// 13.

	public String getApplnTitle() {
		String title = driver.getTitle();
		return title;
	}
	// 14.

	public String getApplnUrl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}

	// 15.
	public void selectOptionBytext(WebElement element, String text) {
		select = new Select(element);
		select.selectByVisibleText(text);
	}

	// 16.
	public void selectOptionByValue(WebElement element, String text) {
		select = new Select(element);
		select.selectByValue(text);
	}

	// 17.
	public void selectOptionByIndex(WebElement element, int index) {
		select = new Select(element);
		select.selectByIndex(index);
	}

	// 18.
	public void elementSendKeysJs(WebElement element, String data) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].setAttribute('value','" + data + "')", element);
	}
	// 19.

	public void elementClickJs(WebElement element) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click()", element);
	}

	// 20.
	public void switchChildWindow() {
		String windowHandle = driver.getWindowHandle();
		Set<String> windowHandles = driver.getWindowHandles();
		for (String eachWindowId : windowHandles) {
			if (!windowHandle.equals(eachWindowId)) {
				driver.switchTo().window(eachWindowId);
				break;
			}
		}
	}

	// 21.
	public void switchFrameByIndex(int i) {

		driver.switchTo().frame(i);
	}

	// 22.
	public void switchFrameById(String value) {

		driver.switchTo().frame(value);

	}

	// 23.
	public void switchFrameByElement(WebElement element) {

		driver.switchTo().frame(element);

	}

	// 24.
	public WebElement findLocatorById(String attributeValue) {
		WebElement element = driver.findElement(By.id(attributeValue));
		return element;
	}

	// 25.
	public WebElement findLocatorByName(String attributeValue) {
		WebElement element = driver.findElement(By.name(attributeValue));
		return element;
	}

	// 26.
	public WebElement findLocatorByClassName(String attributeValue) {
		WebElement element = driver.findElement(By.className(attributeValue));
		return element;
	}

	// 27.
	public WebElement findLocatorByXpath(String exp) {
		WebElement element = driver.findElement(By.xpath(exp));
		return element;
	}

	// 28.
	public List<String> getAllOptions(WebElement element) {
		select = new Select(element);
		List<String> allOptionsText = new ArrayList<>();
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			String text = webElement.getText();
			allOptionsText.add(text);
		}
		return allOptionsText;
	}

	// 29.
	public List<String> getAllOptionsValue(WebElement element, String value) {
		select = new Select(element);
		List<String> allOptionsText = new ArrayList<>();
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			String attribute = webElement.getAttribute(value);
			allOptionsText.add(attribute);
		}
		return allOptionsText;
	}

	// 30.
	public List<String> getFirstSelectedOptions(WebElement element) {

		select = new Select(element);
		List<String> allOptionsText = new ArrayList<>();
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			WebElement first = options.getFirst();

		}
		return allOptionsText;

	}
	// 31.

	// 32.
	public static void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}

	public void implicitWait(int secs) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
	}

	// 33.
	// 35.
	public void visibilityOfElement(WebElement element) {
		WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(60));
		driverWait.until(ExpectedConditions.visibilityOf(element));

	}

	// 35.
	public boolean elementIsDisplayed(WebElement element) {
		visibilityOfElement(element);
		boolean displayed = element.isDisplayed();
		return displayed;
	}

	// 36.
	public boolean elementIsEnabled(WebElement element) {
		visibilityOfElement(element);
		boolean enabled = element.isEnabled();
		return enabled;
	}

	// 37.
	public boolean elementIsSelected(WebElement element) {
		visibilityOfElement(element);
		boolean selected = element.isSelected();
		return selected;
	}

	// 41.
	public void elementDeSelectAll(WebElement element) {
		Select select = new Select(element);
		select.deselectAll();

	}

	// 42.
	public void clearValues(WebElement element) {

		element.clear();

	}

	// 43.
	public void screenshot(String fileName) throws IOException {
		screenshot = (TakesScreenshot) driver;
		File screenshotAs = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs,
				new File("C:\\Users\\murug\\eclipse-workspace\\Project\\ScreenShot" + fileName + ".png"));
	}

	// 44.
	public void screenshot(String fileName, WebElement element) throws IOException {
		File screenshotAs = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs,
				new File("C:\\Users\\murug\\eclipse-workspace\\Project\\ScreenShot" + fileName + ".png"));
	}

	// 45.
	public void mouseHoverAction(WebElement element) {

		actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	// 46.
	public void dragAndDrop(WebElement source, WebElement dest) {
		visibilityOfElement(dest);

		if (elementIsDisplayed(dest) && elementIsDisplayed(source)) {
			actions = new Actions(driver);
			actions.dragAndDrop(source, dest).perform();
		}
	}

	// 47.
	public void rightClick(WebElement element) {

		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();

	}

	// 48.
	public void doubleClick(WebElement element) {

		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();

	}

	// 49.
	public void elementSendKeysEnter(WebElement element, String data) {
		visibilityOfElement(element);

		if (elementIsDisplayed(element) && elementIsEnabled(element)) {
			element.sendKeys(data, Keys.ENTER);
		}
	}

	// 50.
	public void navigationCommandTo(String url) {

		driver.navigate().to(url);

	}

	public void navigationCommandBack() {

		driver.navigate().back();

	}

	public void navigationCommandForward() {

		driver.navigate().forward();

	}

	public void navigationCommandRefresh() {

		driver.navigate().refresh();

	}
	// 51.

	public void scroll(WebElement element) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].scrollIntoView()", element);

	}

	// 52.
	public void createCellAndSetCellData(String url, String sheetName, int rownum, int cellnum, String data)
			throws IOException {
		File file = new File(url);

		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rownum);
		Cell cell = row.createCell(cellnum);
		cell.setCellValue(data);
		FileOutputStream fileOutputStream = new FileOutputStream(file);
		workbook.write(fileOutputStream);
	}

	public void updateCellData(String url, String sheetName, int rownum, int cellnum, String oldData, String newData)
			throws IOException {
		File file = new File(url);
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rownum);
		Cell cell = row.getCell(cellnum);
		DataFormatter dataFormatter = new DataFormatter();
		String value = dataFormatter.formatCellValue(cell);
		if (value.equals(oldData)) {
			cell.setCellValue(newData);
		}
		FileOutputStream fileOutputStream = new FileOutputStream(file);
		workbook.write(fileOutputStream);
	}

	public String getCellData(String url, String sheetName, int rownum, int cellnum) throws IOException {
		File file = new File(url);

		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rownum);
		Cell cell = row.getCell(cellnum);
		DataFormatter dataFormatter = new DataFormatter();
		String value = dataFormatter.formatCellValue(cell);
		return value;
	}

	public void waits() throws InterruptedException {

		Thread.sleep(3000);

	}

}
