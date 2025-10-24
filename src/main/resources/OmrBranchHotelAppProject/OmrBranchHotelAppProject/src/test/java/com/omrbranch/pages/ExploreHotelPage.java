package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class ExploreHotelPage extends BaseClass {

	By textWelcome=By.xpath("//android.widget.TextView[@resource-id='header_welcome']");
	
	By textExploreHotel=By.xpath("//android.widget.TextView[@resource-id=\"search_explore_hotel\"]");
	
	By selectstate=By.xpath("//android.view.ViewGroup[@content-desc=\'search_select_state\']/android.widget.ImageView[2]");
	
	By ddState=By.xpath("//android.widget.ScrollView[@content-desc='search_select_state flatlist']");
	
	By selectcity=By.xpath("//android.view.ViewGroup[@content-desc=\'search_select_city\']/android.widget.ImageView[2]");
	
	By ddCity=By.xpath("//android.widget.ScrollView[@content-desc='search_select_city flatlist']");
	
	By selectRoomtype=By.xpath("//android.view.ViewGroup[@content-desc=\"search_room_type\"]/android.widget.ImageView[2]");
	
	By ddRoomtype=By.xpath("//android.widget.ScrollView[@content-desc='search_room_type flatlist']");
	
	By startdate=By.xpath("//android.view.ViewGroup[@resource-id=\"search_view_container\"]/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.ImageView");
	
	By confirmbutton=By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
	
	By outdate=By.xpath("//android.view.ViewGroup[@resource-id=\"search_view_container\"]/android.view.ViewGroup[5]/android.view.ViewGroup/android.widget.ImageView");
	
	By confmbutton=By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");
	
	By selectroom=By.xpath("//android.view.ViewGroup[@content-desc=\"search_select_no_of_rooms\"]/android.widget.ImageView[2]");
	
	By ddRooms=By.xpath("No of Rooms //android.widget.ScrollView[@content-desc='search_select_no_of_rooms flatlist']");
	
	By selectadults=By.xpath("//android.view.ViewGroup[@content-desc=\"search_select_no_of_adults\"]/android.widget.ImageView[2]");
	
	By ddAdults=By.xpath("//android.widget.ScrollView[@content-desc='search_select_no_of_adults flatlist']");
    	
	By selectchildren=By.xpath("//android.widget.EditText[@resource-id=\"search_no_of_children\"]");
	
	By searchbtn=By.xpath("//android.widget.TextView[@text=\"Search\"]");
	
	By txtstateErrormessage=By.xpath("//android.widget.TextView[@text='Please select state']");
	
	By txtcityErrormessage=By.xpath("//android.widget.TextView[@text='Please select city']");
	
	By checkIndateerrormessage=By.xpath("//android.widget.TextView[@text='Please select Check-in date']");
	
	By checkOutErrormessage=By.xpath("//android.widget.TextView[@text='Please select Check-out date']");
	
	By noOfRoomsErrormessage=By.xpath("//android.widget.TextView[@text='Please select no. of rooms']");
	
	By noOfAdultsErrormessage=By.xpath("//android.widget.TextView[@text='Please select no. of adults']");
	
	
	public String headerText() {
	     
		String elementGetText7 = elementGetText(findElement(textWelcome));
		return elementGetText7;
	}
	
	public void searchHotel(String state,String city,String roomtype,String rooms,String adults,String child) {

		elementClick(findElement(selectstate));
		selectDropDownOption(findElements(ddState),state);
		//swipeToElement(ddState);
		elementClick(findElement(selectcity));
		selectDropDownOption(findElements(ddCity), city);
		elementClick(findElement(selectRoomtype));
		selectDropDownOption(findElements(ddRoomtype), roomtype);
		elementClick(findElement(startdate));
	    elementClick(findElement(confirmbutton));
	    elementClick(findElement(outdate));
	    elementClick(findElement(confmbutton));
	    elementClick(findElement(selectroom));
	    selectDropDownOption(findElements(ddRooms), rooms);
	    elementClick(findElement(selectadults));
	    selectDropDownOption(findElements(ddAdults), adults);
	    elementClick(findElement(selectchildren));
	    elementSendKeys(findElement(selectchildren),child);
	    elementClick(findElement(searchbtn));
	    
	    }
	
    public void selectHotel(String state,String city,String rooms,String adults) {
		
    	elementClick(findElement(selectstate));
    	selectDropDownOption(findElements(ddState),state);
		elementClick(findElement(selectcity));
		selectDropDownOption(findElements(ddCity), city);
        elementClick(findElement(startdate));
	    elementClick(findElement(confirmbutton));
	    elementClick(findElement(outdate));
	    elementClick(findElement(confmbutton));
	    elementClick(findElement(selectroom));
	    selectDropDownOption(findElements(ddRooms), rooms);
	    elementClick(findElement(selectadults));
	    selectDropDownOption(findElements(ddAdults), adults);
	    
	    }
    
    public void elementClickSearchBtn() {
    	
    	elementClick(findElement(searchbtn));
    	
	}
	
    public String errorState() {
        String elementGetText = elementGetText(findElement(txtstateErrormessage));
		return elementGetText;
    }
    
    public String errorCity() {
		String elementGetText2 = elementGetText(findElement(txtcityErrormessage));
		return elementGetText2;
		
	}
    
    public String errorCheckinDate() {
        String elementGetText3 = elementGetText(findElement(checkIndateerrormessage));
    	return elementGetText3;
    }
	
    public String errorCheckoutDate() {
        String elementGetText4 = elementGetText(findElement(checkOutErrormessage));
    	return elementGetText4;
	}
    
    public String errorRoomMessage() {
    	String elementGetText5 = elementGetText(findElement(noOfRoomsErrormessage));
    	return elementGetText5;
    }	
    
    public String errorAdultsMessage() {
        String elementGetText6 = elementGetText(findElement(noOfAdultsErrormessage));
    	return elementGetText6;
	}
    

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
