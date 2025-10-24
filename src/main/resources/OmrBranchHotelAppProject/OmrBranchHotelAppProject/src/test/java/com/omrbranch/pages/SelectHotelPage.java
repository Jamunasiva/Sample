package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class SelectHotelPage extends BaseClass {
	
	public static String hotelName,hotelPrice;
	
	By txtSelectHotel = By.xpath("//android.widget.TextView[@text='Search']");
    By txtHotelName = By.xpath("//android.widget.TextView[@resource-id='hotel_name']");
    By txtHotelPrice = By.xpath("//android.widget.TextView[@resource-id='hotel_price_with_tax']");
    By btnContinue = By.xpath("//android.view.ViewGroup[@resource-id='hotel_continue_button']");
	By btnOk = By.xpath("//android.widget.Button[@resource-id='android:id/button2']");
	

    public String hotelText() {

    	String hotel = elementGetText(findElement(txtSelectHotel));
    	
    	return hotel;
}
	
	public void selectHotel() {
		
        swipe();    	
        elementClick(findElement(btnContinue));
        elementClick(findElement(btnOk));
	} 
	
	public void getHotelName() {

		hotelName=elementGetText(findElement(txtHotelName));
	}
	
	public void getHotelPrice() {
     
		hotelPrice=elementGetText(findElement(txtHotelPrice));
	}

}
