package com.pageobjectmanager;

import com.pageobjectmodel.CheckOutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.PlaceOrderPage;
import com.pageobjectmodel.SearchProductPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private LoginPage loginPage;
	private FileReaderManager fileReader;
	private static PageObjectManager pageObjectManager;
	private SearchProductPage searchProduct;
	private CheckOutPage checkOutPage;
	private PlaceOrderPage placeOrderPage;

	

	public CheckOutPage getCheckOutPage() {
		if (checkOutPage == null) {
			checkOutPage = new CheckOutPage();
		}
		return checkOutPage;
	}
	
	public PlaceOrderPage getPlaceOrderPage() {
		if (placeOrderPage == null) {
			placeOrderPage = new PlaceOrderPage();
		}
		return placeOrderPage;
	}

	public SearchProductPage getSearchProduct() {
		if (searchProduct == null) {
			searchProduct = new SearchProductPage();
		}

		return searchProduct;
	}

	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}

	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}

	

	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}

}
