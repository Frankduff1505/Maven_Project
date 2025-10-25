package com.runner;

import com.base.BaseClass;
import com.pageobjectmanager.PageObjectManager;

public class TestRunner extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLoginPage();
		PageObjectManager.getPageObjectManager().getSearchProduct().searchProduct();
		PageObjectManager.getPageObjectManager().getCheckOutPage().loadCheckOutPage();
		PageObjectManager.getPageObjectManager().getPlaceOrderPage().placeOrder();

	}
}
