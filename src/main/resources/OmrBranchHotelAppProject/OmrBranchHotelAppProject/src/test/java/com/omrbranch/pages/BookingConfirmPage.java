package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class BookingConfirmPage extends BaseClass {
	
	
	By textorderId=By.xpath("");

	
	public static String orderId;

	public void getOrderId() {

		orderId = elementGetText(findElement(textorderId));

	}
	
	
	
	
}
