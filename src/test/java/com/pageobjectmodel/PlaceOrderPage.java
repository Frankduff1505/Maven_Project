package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.PlaceOrderPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class PlaceOrderPage extends BaseClass implements PlaceOrderPageInterfaceElements{

	@FindBy(xpath = name_xpath)
	private WebElement name;
	
	@FindBy(xpath = country_xpath)
	private WebElement country;
	
	@FindBy(xpath = city_xpath)
	private WebElement city;
	
	@FindBy(xpath = creditcard_xpath)
	private WebElement creditcard;
	
	@FindBy(id = month_id)
	private WebElement month;
	
	@FindBy(xpath = year_xpath)
	private WebElement year;
	
	@FindBy(xpath = purchace_xpath)
	private WebElement purchaceorder;
	
	@FindBy(xpath = thankyou_xpath)
	private WebElement thankyou;
	
	@FindBy(xpath = ordermsg_xpath)
	private WebElement ordermsg;
	
	@FindBy(xpath = ok_xpath)
	private WebElement okbutton;
	
	@FindBy(xpath = logout_xpath)
	private WebElement logout;
	
	
	public PlaceOrderPage()
	{
		PageFactory.initElements(driver,this);
	}
	
	public void placeOrder()
	{
		implicitWait(5);
		passInput(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
		passInput(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
		passInput(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
		passInput(creditcard, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("creditcard"));
		passInput(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
		passInput(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
		clickOnElement(purchaceorder);
		dynamicScreenShot("orderplaced");
		System.out.println(getText(thankyou));
		System.out.println(getText(ordermsg));
		clickOnElement(okbutton);
		dynamicScreenShot("homepageafterorderplaced");
		clickOnElement(logout);
		
		
	}
	
	
	
}
