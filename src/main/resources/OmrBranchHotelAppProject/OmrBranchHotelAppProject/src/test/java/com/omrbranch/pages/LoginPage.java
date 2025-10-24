package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class LoginPage extends BaseClass {

	 By txtEmailId=By.xpath("//android.widget.EditText[@content-desc='Email Address']");
	
	 By txtPassword=By.xpath("//android.widget.EditText[@content-desc='Password']");
	
	By btnLogin=By.xpath("//android.widget.TextView[@text='Login']");
	
	By texterrorMessage=By.xpath("//android.widget.TextView[@resource-id=\"login_error_message\"]");
	
		
	public void login(String userName,String password) {

		elementSendKeys(findElement(txtEmailId), userName);
		
		elementSendKeys(findElement(txtPassword), password);
		
		elementClick(findElement(btnLogin));
		
	}
	
	public String getLoginErrorMessageText() {
		
		 String elementGetText = elementGetText(findElement(texterrorMessage));
		
		 return elementGetText;
	}


	
	public void clickLoginButton() {
		
		elementClick(findElement(btnLogin));

	}
	
		
	
	
	
	}


	    
	    
	

		


