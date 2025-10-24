package com.omrbranch;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Classtest_BaseClass {

	WebDriver driver;
	JavascriptExecutor executor;
	Select select;
	TakesScreenshot screenshot;
	Alert alert;
	Actions actions;

	// 1.

	public void browserChromeLaunch() {
		driver = new ChromeDriver();
	}

	// 2.
	public void browserFirefoxLaunch1() {
		driver = new FirefoxDriver();
	}

	// 3.
	public void browserEdgeLaunch() {
		driver = new EdgeDriver();
	}

	// 4.
	public void enterApplnUrl(String url) {
		driver.get(url);
	}

	// 5.
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	// 6.

	public void elementSendKeys(WebElement element, String data) {
		visibilityOfElement(element);

		if (elementIsDisplayed(element) && elementIsEnabled(element)) {
			element.sendKeys(data);
		}

	}

	public void dragAndDrop1(WebElement source, WebElement dest) {
		visibilityOfElement(dest);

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
	public String elementGetDomPropertyValue1(WebElement element, String attributeName) {
		visibilityOfElement(element);
		String domProperty = null;
		if (elementIsDisplayed(element)) {
			domProperty = element.getDomProperty(attributeName);
		}
		return domProperty;
	}

	// 12.
	public void Close() {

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

	public void scroll(WebElement element) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].scrollIntoView()", element);

	}

	// 19. click button to Java script

	public void clickButton(WebElement element) {
		select = new Select(element);
		element.click();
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

	// 21. Frame by Index
	public void switchtoFrameByIndex(int i) {

		driver.switchTo().frame(i);

	}

	// 22. frame by frame id
	public void switchtoFramebyId(String value) {
		driver.switchTo().frame(value);

	}

	// 23. frame by element
	public void switchtoFramebyElement(WebElement element) {
		driver.switchTo().frame(element);
	}

	// 24.
	public WebElement findLocatorById(String attributeValue) {
		WebElement element = driver.findElement(By.id(attributeValue));
		return element;
	}

	// 25
	public WebElement findLocatorByName(String attributeValue) {
		WebElement element = driver.findElement(By.name(attributeValue));
		return element;
	}

	// 26
	public WebElement findLocatorByClassName(String attributeValue) {
		WebElement element = driver.findElement(By.className(attributeValue));
		return element;
	}

	// 27

	public WebElement findLocatorByXpath(String exp) {
		WebElement element = driver.findElement(By.xpath(exp));
		return element;
	}

	// 28
	public List<String> getAllOptionstext(WebElement element) {
		select = new Select(element);
		List<String> allOptionsText = new ArrayList<>();
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			String text = webElement.getText();
			allOptionsText.add(text);
		}
		return allOptionsText;
	}

	// 29 not completed
	public List<String> getAllOptionsvalue(WebElement element) {
		select = new Select(element);
		List<String> allOptionsText = new ArrayList<>();
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			String value = webElement.getText();
			allOptionsText.add("value");
		}
		return allOptionsText;
	}

	// 30. not completed First selected text dropdown

	public void getFirstseleDropdown(WebElement element) {
		select = new Select(element);
		visibilityOfElement(element);
		if (elementIsDisplayed(element))
			;

		String s = select.getFirstSelectedOption().getText();
	}

	// 31. Select boolean MultiDropDown

	public boolean multipleDropDown(WebElement element)

	{
		visibilityOfElement(element);
		if (element.isDisplayed()) {
			select = new Select(element);
			{

				return select.isMultiple();
			}
		}
		return false;

	}

	// 32.

	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}

	// 33.Explicit wait for visibility of

	public void explicitwaitvisibility()

	{
		WebDriverWait waitexp = new WebDriverWait(driver, Duration.ofSeconds(50));
	}

	// 34.
	public boolean elementIsDisplayed(WebElement element) {
		visibilityOfElement(element);
		boolean displayed = element.isDisplayed();
		return displayed;
	}

	// 35.
	public boolean elementIsEnabled(WebElement element) {
		visibilityOfElement(element);
		boolean enabled = element.isEnabled();
		return enabled;
	}

	// 36.
	public boolean elementIsSelected(WebElement element) {
		visibilityOfElement(element);
		boolean enabled = element.isSelected();
		return enabled;
	}

	// 37. select.deselectAll()

	public void deSelectAll(WebElement element) {
		Select select = new Select(element);
		select.deselectAll();
	}

	// 38. clear value text box

	public void clearValuetextBox(WebElement element)

	{
		element.clear();
	}

	// 39.
	public void screenshot(String fileName) throws IOException {
		screenshot = (TakesScreenshot) driver;
		File screenshotAs = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs, new File(
				"C:\\Users\\Velmurugan\\eclipse-workspace\\FrameworkClass930AM\\images\\" + fileName + ".png"));
	}

	// 40.

	public void screenshot(String fileName, WebElement element) throws IOException {
		File screenshotAs = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs, new File(
				"C:\\Users\\Velmurugan\\eclipse-workspace\\FrameworkClass930AM\\images\\" + fileName + ".png"));
	}

	// 41.Mouse Over action
	public void mouseoverAction(WebElement element) {
		actions = new Actions(driver);
		actions.moveToElement(element).perform();

	}

	// 42.

	public void dragAndDrop(WebElement source, WebElement dest) {
		visibilityOfElement(dest);

		if (elementIsDisplayed(dest) && elementIsDisplayed(source)) {
			actions = new Actions(driver);
			actions.dragAndDrop(source, dest).perform();
		}
	}

	// 43. right click
	public void rightClickAction(WebElement element) {
		actions = new Actions(driver);
		actions.contextClick(element).perform();

	}

	// 44. Double Click
	public void doubleClickAction(WebElement element) {
		actions = new Actions(driver);
		actions.doubleClick(element).perform();

	}

	// 45.
	public void elementSendKeysEnter(WebElement element, String data) {
		visibilityOfElement(element);

		if (elementIsDisplayed(element) && elementIsEnabled(element)) {
			element.sendKeys(data, Keys.ENTER);
		}
	}

	public void visibilityOfElement(WebElement element) {
		// TODO Auto-generated method stub

	}

	// 46. navigation url
	public void navigateTo() {
		driver.navigate().to("url");

	}

	public void navigateBack() {
		driver.navigate().back();
	}

	public void navigateBackward() {
		driver.navigate().forward();
	}

	public void navigateRefresh() {
		driver.navigate().refresh();
	}
	// 47.

	public void scroll1(WebElement element) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].scrollIntoView()", element);

	}

}
