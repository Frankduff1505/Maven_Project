package com.interfaceelements;

public interface PlaceOrderPageInterfaceElements {

	String name_xpath = "//input[@id='name']";
	
	String country_xpath = "//input[@id='country']";
	
	String city_xpath = "//input[@id='city']";
	
	String creditcard_xpath = "//input[@id='card']";
	
	String month_id = "month";
	
	String year_xpath = "//input[@id='year']";
	
	String purchace_xpath = "//button[@onclick='purchaseOrder()']";
	
	String thankyou_xpath = "//h2[text()='Thank you for your purchase!']";
	
	String ordermsg_xpath = "//p[@class='lead text-muted ']";
	
	String ok_xpath = "//button[@class='confirm btn btn-lg btn-primary']";
	
	String logout_xpath = "//a[@onclick='logOut()']";
	
	
	
}
