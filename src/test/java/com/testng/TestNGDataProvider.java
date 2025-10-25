package com.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;

public class TestNGDataProvider {

	@DataProvider(name = "excelDataprovider")
	public Object[][] dataProviderMethod() {
		String filepath = System.getProperty("user.dir") + "\\ExcelTestData\\TestData.xlsx";
		String sheetName = "data";
		return ExcelUtility.getExcelData(filepath, sheetName);

	}

	@Test(dataProvider = "excelDataprovider")
	private void testMethod(String username, String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
		System.out.println("UserName : " + username + "| password : " + password);
	}

}
