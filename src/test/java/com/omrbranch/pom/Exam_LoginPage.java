package com.omrbranch.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.Baseclass;

public class Exam_LoginPage extends Baseclass {


	public Exam_LoginPage() {
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(id="username_omr")
	private WebElement txtEmailId;
	
	@FindBy(id="password_omr")
	private WebElement txtPassword;
	
	@FindBy(name="greentechomr")
	private WebElement btnLogin;
	
	public void login(String userName,String password) {
		elementSendKeys(txtEmailId, userName);
		elementSendKeys(txtPassword, password);
		elementClick(btnLogin);
		
	
	}
	

}
