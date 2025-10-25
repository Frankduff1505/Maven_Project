package com.pageobjectmodel;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.SearchProductPageInterfaceElements;

public class SearchProductPage extends BaseClass implements SearchProductPageInterfaceElements{

	@FindBy(xpath = category_xpath)
	private WebElement category;
	
	@FindBy(xpath = product_xpath)
	private WebElement product;
	
	@FindBy(xpath = addtocart_xpath)
	private WebElement addtocart;
	
	@FindBy(xpath = cart_xpath)
	private WebElement cart;
	
	
	public SearchProductPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public void searchProduct() throws InterruptedException
	{
		implicitWait(10);
		clickOnElement(category);
		Thread.sleep(5000);
		dynamicScreenShot("searchedProducts");
		scroll(cart, "scroll down");
		//explicitWait(product, 10);
		Thread.sleep(5000);
		clickOnElement(product);
		explicitWait(addtocart, 10);
		clickOnElement(addtocart);
		Thread.sleep(5000);
		System.out.println(handleAlerts("text"));
		handleAlerts("accept");
		
		
	}
	
}
