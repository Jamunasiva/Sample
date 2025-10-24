package com.omrbranch.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.Baseclass;


public class Exam_SearchProductPage extends Baseclass{
	
	public Exam_SearchProductPage() {

		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(id="login_message")
	private WebElement textLoginMessage;
	
	public String getLoginMessageText() {
		return elementGetText(textLoginMessage);
	}
	

}
