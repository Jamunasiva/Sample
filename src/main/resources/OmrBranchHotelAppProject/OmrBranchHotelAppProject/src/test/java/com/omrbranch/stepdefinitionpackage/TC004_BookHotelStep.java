package com.omrbranch.stepdefinitionpackage;

import com.omrbranch.pagamanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC004_BookHotelStep {
	
	PageObjectManager pom=new PageObjectManager();
	
	@When("User scroll down and  add Guest Details {string},{string},{string},{string} and {string}")
	
	public void user_scroll_down_and_add_guest_details_and(String salutation, String firstName, String lastName, String mobileNo, String emailId) {
	
     pom.getBookHotelPage().addGuestDetails(salutation, firstName, lastName, mobileNo, emailId);
		
	}
	
	@When("User add GST Details {string},{string} and {string}")
	
	public void user_add_gst_details_and(String gstNo, String companyName, String companyAddress) {
		
		pom.getBookHotelPage().addGstDetails(gstNo, companyName, companyAddress);
		
	   }
	
	@When("User add Special Request {string}")
	
	public void user_add_special_request(String string) {
		
		pom.getBookHotelPage().addSpecialReq(string);
		
	    }
	
	@When("User click credit\\/Debit\\/ATM Card and click card type as debit card and enter the payment details")
	
	public void user_click_credit_debit_atm_card_and_click_card_type_as_debit_card_and_enter_the_payment_details(io.cucumber.datatable.DataTable dataTable) {
	  
		pom.getBookHotelPage().addPayment(null, null, null, null, null, null, null);
		
		}
	
	@When("User should verify after hotel booking success message {string} and save the order ID")
	
	public void user_should_verify_after_hotel_booking_success_message_and_save_the_order_id(String string) {
	
		
	}
	
	@Then("User should verify same selected Hotel is booked or not")
	
	public void user_should_verify_same_selected_hotel_is_booked_or_not() {
	
	}

	@When("User scrolls down, save the second hotel name and hotel price")
	
	public void user_scrolls_down_save_the_second_hotel_name_and_hotel_price() {
	
	}
	
	@When("User select the second hotel and click ok to proceed to next page")
	
	public void user_select_the_second_hotel_and_click_ok_to_proceed_to_next_page() {
	
	}
	
	@When("User click credit\\/Debit\\/ATM Card and click card type as credit card and enter the payment details")
	
	public void user_click_credit_debit_atm_card_and_click_card_type_as_credit_card_and_enter_the_payment_details(io.cucumber.datatable.DataTable dataTable) {
	
		throw new io.cucumber.java.PendingException();
	}
	
	@When("User scrolls down, save the last hotel name and hotel price")
	
	public void user_scrolls_down_save_the_last_hotel_name_and_hotel_price() {
	
	}
	
	@When("User select the last hotel and click ok to proceed to next page")
	
	public void user_select_the_last_hotel_and_click_ok_to_proceed_to_next_page() {
	
	}






}
