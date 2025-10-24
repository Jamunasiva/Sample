package com.omrbranch.pages;

import org.openqa.selenium.By;

import com.omrbranch.baseclass.BaseClass;

public class BookHotelPage extends BaseClass {
	
	public static String hotelName,hotelPrice;
	
	By firsthotelName=By.xpath("//android.widget.TextView[@resource-id='hotel_name']");
	
	By firsthotelPrice=By.xpath("//android.widget.TextView[@resource-id='hotel_price_with_tax']");

	By rdoBtn=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_booking_for'])[1]");
	
	By salutations=By.xpath("//android.widget.TextView[@text='Select Salutation']");
	
	By ddSalutation=By.xpath("//android.widget.ScrollView[@content-desc=\\'book_hotel_salutation flatlist\\']/android.view.ViewGroup");
	
	By txtFirstname=By.xpath("//android.widget.EditText[@content-desc='book_hotel_first_name']");
	
	By txtLastname=By.xpath("//android.widget.EditText[@content-desc='book_hotel_last_name']");
	
	By txtMobileno=By.xpath("//android.widget.EditText[@content-desc='book_hotel_mobile_no']");
	
	By txtEmailid=By.xpath("//android.widget.EditText[@content-desc='book_hotel_email']");
	
    By gst=By.xpath("//android.view.ViewGroup[@resource-id=\'book_hotel_enter_gst\']/android.widget.ImageView");
	
	By registrationNo=By.xpath("//android.widget.EditText[@resource-id=\'book_hotel_registration\"\']");
	
	By compnyName=By.xpath("//android.widget.EditText[@resource-id=\'book_hotel_company_name\']");
	
	By compnyAddress=By.xpath("//android.widget.EditText[@resource-id=\'book_hotel_company_name\']");
	
	By btnNext=By.xpath("//android.widget.TextView[@text='Next']");
    
	By lateCheckIn=By.xpath("//android.widget.TextView[@resource-id=\'filter_option_late\']");
	
	By anyOtherReqest=By.xpath("//android.widget.EditText[@content-desc=\'TextInput\']");
	
	By btnNext1=By.xpath("//android.view.ViewGroup[@resource-id=\'book_hotel_next_button\']");
	
    By clickCard=By.xpath("//android.view.View[@resource-id=\'step-3\']/android.view.View/android.view.View[3]/android.view.View");
	
	By selectCardtype=By.xpath("//android.view.View[@resource-id=\'payment_type\']");
	  
	By ddCardType=By.xpath("//android.widget.ListView");
	
	By debitCredit=By.xpath("//android.view.View[@resource-id=\'card_type\']");
	
	By dddebitCredit=By.xpath("//android.widget.ListView");
	
	By cardNo=By.xpath("//android.widget.EditText[@resource-id=\'card_no\']");
	
	By nameIncard=By.xpath("//android.widget.EditText[@resource-id=\'card_no\']\"");
	
	By selectMonth=By.xpath("//android.view.View[@resource-id=\'card_month\']");
	
	By ddMonth=By.xpath("//android.widget.ListView");
	
	By month=By.xpath("//android.widget.CheckedTextView[@resource-id=\'android:id/text1\' and @text=\"May\"]");
	
	By selectYear=By.xpath("//android.view.View[@resource-id=\'card_year\']");
	
	By ddYear=By.xpath("//android.widget.ListView");
	
	By year=By.xpath("//android.widget.CheckedTextView[@resource-id=\'android:id/text1\' and @text=\"2027\"]");
	
	By cvv1=By.xpath("//android.widget.EditText[@resource-id=\'cvv\']");
	
	By btnBubmit=By.xpath("//android.widget.Button[@resource-id=\'submitBtn\']");


		public void addGuestDetails(String salutation, String firstName, String lastName, String mobileNo, String emailId) {

			elementClick(findElement(rdoBtn));
		    elementClick(findElement(salutations));
		    selectDropDownOption(findElements(ddSalutation), salutation);
		    elementSendKeys(findElement(txtFirstname), firstName);
		    elementSendKeys(findElement(txtLastname),lastName );
		    elementSendKeys(findElement(txtMobileno),mobileNo );
		    elementSendKeys(findElement(txtEmailid), emailId); 
		    elementClick(findElement(btnNext));
		}

		public void addGstDetails(String gstNo, String companyName, String companyAddress) {
			
			elementClick(findElement(gst));
			elementSendKeys(findElement(registrationNo), gstNo);
            elementSendKeys(findElement(compnyName), companyName);	
            elementSendKeys(findElement(compnyAddress), companyAddress);

		}

		public void addSpecialReq(String message) {
			
			elementClick(findElement(lateCheckIn));
			elementSendKeys(findElement(anyOtherReqest), message);
			elementClick(findElement(btnNext1));

		}

		public void addPayment(String paymentType, String selectCard, String cardNum, String cardName, String expMonth,
				String expYear, String cvv) {
			
			elementClick(findElement(clickCard));
			switchToWebview();
			
			elementClick(findElement(selectCardtype));
            selectDropDownOption(findElements(ddCardType), paymentType);
            elementClick(findElement(debitCredit));
            selectDropDownOption(findElements(dddebitCredit), selectCard);
            elementSendKeys(findElement(cardNo), cardNum);
            elementSendKeys(findElement(nameIncard), cardName);
            elementClick(findElement(selectMonth));
            selectDropDownOption(findElements(ddMonth), expMonth);
            elementClick(findElement(selectYear));
			selectDropDownOption(findElements(ddYear), expYear);
            elementSendKeys(findElement(cvv1), cvv);			
			}
		
		public void getHotelName() {

			hotelName=elementGetText(findElement(firsthotelName));
		}
		
		public void getHotelPrice() {

			hotelPrice=elementGetText(findElement(firsthotelPrice));
		}

	







		}
















	

