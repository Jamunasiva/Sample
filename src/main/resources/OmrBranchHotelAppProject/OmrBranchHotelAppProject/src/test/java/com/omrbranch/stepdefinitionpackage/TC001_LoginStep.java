package com.omrbranch.stepdefinitionpackage;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pagamanager.PageObjectManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_LoginStep extends BaseClass{
	
	PageObjectManager pom=new PageObjectManager();

	@Given("User is on the OMR Branch hotel page")
	public void user_is_on_the_omr_branch_hotel_page() throws FileNotFoundException, IOException {
		
		launchApp(getPropertyFileValue("platformName"),getPropertyFileValue("platformVersion"),
				
				getPropertyFileValue("appPackage"),getPropertyFileValue("appActivity"),
				
				getPropertyFileValue("deviceName"),getPropertyFileValue("automationName"));
		
		}
	
	
	@When("User enter {string} and {string} and click login")
	
	public void user_enter_and_and_click_login(String userName, String password) {
		
		pom.getLoginpage().login(userName, password);
	}
	@Then("User should verify success message after login {string}")
	
	public void user_should_verify_success_message_after_login(String expectedMsg) {
		
		String actualMsg = pom.getExploreHotelPage().headerText();
		Assert.assertEquals("Verify welcome message", expectedMsg,actualMsg);
		
		
	}

	@Then("User should verify error message after login {string}")
	public void user_should_verify_error_message_after_login(String Invalid) {
		
		String loginErrorMessageText = pom.getLoginpage().getLoginErrorMessageText();
		
		Assert.assertEquals("Verify invalid error message", Invalid,loginErrorMessageText);
	}


	@When("User click on login button")
	public void user_click_on_login_button() {
		
		pom.getLoginpage().clickLoginButton();
	}
	
	






}
