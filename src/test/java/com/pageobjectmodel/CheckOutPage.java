package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.CheckOutPageInterfaceElement;

public class CheckOutPage extends BaseClass implements CheckOutPageInterfaceElement {

	
	@FindBy(xpath = cart_xpath)
	private WebElement cart;
	
	@FindBy(xpath = placeorder_xpath)
	private WebElement placeorder;
	
	@FindBy(xpath = ordername_xpath)
	private WebElement ordername;
	
	
	public CheckOutPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public void loadCheckOutPage()
	{
		implicitWait(5);
		clickOnElement(cart);
		explicitWait(ordername, 20);
		dynamicScreenShot("cartpage");
		clickOnElement(placeorder);
	}
	
	
}
