package com.omrbranch.pom;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.Baseclass;

public class SearchProductPage extends Baseclass {
	
	public SearchProductPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="search")
	private WebElement txtSearchBox;
	
	public WebElement gettextSearchBox() {
		return txtSearchBox;
	}
	

 public void productSearch(String productName) {
	 elementSendKeys(txtSearchBox, productName);
 
 }


 public String getLoginMessageText() {
	// TODO Auto-generated method stub
	return null;
 }
}