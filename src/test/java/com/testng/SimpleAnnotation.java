package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SimpleAnnotation {

	@BeforeSuite
	private void propertyString()
	{
		System.out.println("PROPERTY STRING");
	}
	
	@BeforeTest
	private void launchBrowser()
	{
		System.out.println("BROWSER LAUNCH");
	}
	
	@BeforeClass
	private void launchUrl()
	{
		System.out.println("URL LAUNCH");
	}
	
	@BeforeMethod
	private void login()
	{
		System.out.println("LOGIN");
	}
	
	@Test
	private void women()
	{
		System.out.println("WOMEN");
	}
	
	@Test
	private void men()
	{
		System.out.println("MEN");
	}
	
	@Test
	private void kid()
	{
		System.out.println("KID");
	}
	
	@AfterMethod
	private void logOut()
	{
		System.out.println("LOGOUT");
	}
	
	@AfterClass
	private void screenShot()
	{
		System.out.println("SCREEN SHOT");
	}
	
	@AfterTest
	private void closeBrowser()
	{
		System.out.println("BROWSER CLOSE");
	}
	
	@AfterSuite
	private void bowerTermination()
	{
		System.out.println("BROWSER TERMINATION");
	}
}
