package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class MyBookingPage extends BaseClass {
	
	By textWelcome=By.xpath("//a[contains(text(),'Rameena')]");
	
	By myAccount=By.xpath("(//a[contains(text(),'My')])[2]");
	
	By searchId=By.xpath("//input[@name='search']");
	
	By edit=By.xpath("(//button[text()='Edit'])[1]");
	
	By checkin=By.xpath("(//input[@type='text'])[1]");
     
	By checkInDate=By.xpath("//a[text()='2']");
	
	By checkOut=By.xpath("(//input[@type='text'])[2]");
	
	By checkOutDate=By.xpath("//a[text()='5']");
			
	By confirm=By.xpath("//button[text()='Confirm']");
	
	By editbookingText=By.xpath("//li[text()='Booking updated successfully']");
	
	By cancel=By.xpath("(//a[text()='Cancel'])[1]");
	
	By cancelbookingText=By.xpath("//li[text()='Your booking cancelled successfully']");

	
	public void changeBooking(String modifyDate,String modifyoutDate, String orderId) {
		
		switchToWebview();
		elementClick(findElement(textWelcome));
		elementClick(findElement(myAccount));
		sendkeysEnter(findElement(searchId), orderId);
		elementClick(findElement(edit));
		elementClick(findElement(checkin));
		elementSendKeys(findElement(checkin), modifyDate);
		elementClick(findElement(checkOut));
		elementSendKeys(findElement(checkOutDate), modifyoutDate);
		elementClick(findElement(confirm));
		
		}
	
	public String textEditBooking() {

		String elementGetText1 = elementGetText(findElement(editbookingText));
		return elementGetText1;
	}

	public void cancelOrderId(String orderId) {
		
		elementClick(findElement(cancel));
		alert();
	}
	
	public String textCancelBooking() {

		String elementGetText2 = elementGetText(findElement(cancelbookingText));
		return elementGetText2;
	}

	
}
