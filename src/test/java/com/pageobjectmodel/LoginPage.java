package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends BaseClass implements LoginPageInterfaceElements {

	@FindBy(xpath = login_xpath)
	private WebElement login;

	@FindBy(id = userid_id)
	private WebElement username;

	@FindBy(id = password_id)
	private WebElement password;

	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	
	@FindBy(xpath = signup_xpath)
	private WebElement signup;
	
	@FindBy(id = nameofuser_id)
	private WebElement nameofuser;

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public void validLoginPage() throws InterruptedException {
		implicitWait(10);
		clickOnElement(login);
		explicitWait(username, 3);
		passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
		clickOnElement(signup);
		Thread.sleep(5000);
		dynamicScreenShot("homepage");
	}

}
