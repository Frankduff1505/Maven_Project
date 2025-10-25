package com.testng;

import org.testng.annotations.Test;

public class GroupingClass {

	@Test(groups = "VEG")
	private void idly()
	{
		System.out.println("IDLY");
	}
	
	@Test(groups = "VEG")
	private void dosa()
	{
		System.out.println("DOSA");
	}
	
	@Test(groups = "VEG")
	private void vadai()
	{
		System.out.println("VADAI");
	}
	
	@Test(groups = "NONVEG")
	private void fish()
	{
		System.out.println("FISH");
	}
	
	@Test(groups = "NONVEG")
	private void mutton()
	{
		System.out.println("MUTTON");
	}
	
	@Test(groups = "NONVEG")
	private void chicken()
	{
		System.out.println("CHICKEN");
	}
	
	@Test(groups = "EC")
	private void tv()
	{
		System.out.println("TV");
	}
	
	@Test(groups = "EC")
	private void speeker()
	{
		System.out.println("SPEEKER");
	}
}
