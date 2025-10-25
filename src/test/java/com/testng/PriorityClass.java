package com.testng;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class PriorityClass {

	@Ignore
	@Test
	private void login()
	{
		System.out.println("LOGIN");
	}
	
	@Test(priority = 0, enabled = false)
	private void search()
	{
		System.out.println("SEARCH");
	}
	
	@Test(priority = 1)
	private void addCart()
	{
		System.out.println("ADD CART ");
	}
}
