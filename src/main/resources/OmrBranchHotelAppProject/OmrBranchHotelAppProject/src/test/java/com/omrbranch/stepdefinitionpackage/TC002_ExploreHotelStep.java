package com.omrbranch.stepdefinitionpackage;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pagamanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC002_ExploreHotelStep extends BaseClass {
   
	PageObjectManager pom=new PageObjectManager();
	
	@When("User search hotel {string},{string},{string},{string},{string},{string},{string} and {string}")
	
	public void user_search_hotel_and(String state, String city, String roomType, String checkIn, String checkout, String NoofRoom, String NoofAdults, String NoofChilds) {
	
		pom.getExploreHotelPage().searchHotel(state, city, roomType,checkIn,checkout,NoofRoom);
	
	
	
	}
	@Then("User should verify after search hotel success message {string}")
	
	public void user_should_verify_after_search_hotel_success_message(String string) {
		
		pom.getExploreHotelPage().headerText();
	}


	@When("User search hotel {string},{string},{string},{string},{string} and {string}")
	
	public void user_search_hotel_and(String state, String city, String roomType, String rooms, String adults, String child) {
	
		pom.getExploreHotelPage().searchHotel(state, city, roomType, rooms, adults, child);
	
	}


	
	@Then("User click Search button")
	
	public void user_click_search_button() {
		
		pom.getExploreHotelPage().elementClickSearchBtn();
		
	   	}
	
	@Then("User should verify after search hotel error message {string}, {string}, {string}, {string}, {string} and {string}")
	public void user_should_verify_after_search_hotel_error_message_and(String string, String string2, String string3, String string4, String string5, String string6) {
	    
	    pom.getExploreHotelPage().errorState();
	    pom.getExploreHotelPage().errorCity();
	    pom.getExploreHotelPage().errorCheckinDate();
	    pom.getExploreHotelPage().errorCheckoutDate();
	    pom.getExploreHotelPage().errorAdultsMessage();
	    pom.getExploreHotelPage().errorAdultsMessage();
	
	}




	
}
