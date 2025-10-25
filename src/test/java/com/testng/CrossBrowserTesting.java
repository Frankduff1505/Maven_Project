package com.testng;

import org.testng.annotations.Test;

import com.base.BaseClass;

public class CrossBrowserTesting extends BaseClass {

	
	@Test
	private void chromeBrowser()
	{
		launchBrowser("chrome");
		launchUrl("https://www.google.com/");
		System.out.println("Browser ID : " + Thread.currentThread().getId());
	}
	
	@Test
	private void firefoxBrowser()
	{
		launchBrowser("firefox");
		launchUrl("https://www.google.com/");
		System.out.println("Browser ID : " + Thread.currentThread().getId());
	}
	
	@Test
	private void edgeBrowser()
	{
		launchBrowser("edge");
		launchUrl("https://www.google.com/");
		System.out.println("Browser ID : " + Thread.currentThread().getId());
	}
	
	
	
	
	
	
	
	
	
	
	
}
