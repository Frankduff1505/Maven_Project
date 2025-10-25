package com.testng;

import org.testng.annotations.Test;

public class DependsOnMethod {

	@Test
	private void sampleOne()
	{
		int i = 10;
		System.out.println(i/0);
		System.out.println("LOGIN");
	}
	
	@Test
	private void sampleTwo()
	{
		System.out.println("SEARCH");
	}
	
	@Test(dependsOnMethods = {"sampleOne","sampleTwo"})
	private void sampleThree()
	{
		System.out.println("ADD CART ");
	}
}
