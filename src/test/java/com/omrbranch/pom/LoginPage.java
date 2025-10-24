package com.omrbranch.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.Baseclass;

public class LoginPage extends Baseclass {
	public LoginPage() {
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "email")
	private WebElement txtEmailId;

	@FindBy(id = "pass")
	private WebElement txtPassword;

	@FindBy(xpath = "//button[@value='login']")
	private WebElement btnLogin;

	public WebElement getTxtEmailId() {
		return txtEmailId;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}

	public WebElement getBtnLogin() {
		return btnLogin;

	}

	public void login(String Username, String Password) {

		elementSendKeys(txtEmailId, Username);
		elementSendKeys(txtPassword, Password);
		elementClick(btnLogin);

	}

}
