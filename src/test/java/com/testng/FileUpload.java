package com.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.base.BaseClass;

public class FileUpload extends BaseClass {

	@Test
	private void testFile() throws InterruptedException {

		WebDriver driver = launchBrowser("chrome");
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.findElement(By.id("pickfiles")).click();
		Thread.sleep(5000);
		uploadFile("D:\\FileUploadTest\\SimpleBooksAPI.pdf");
		implicitWait(5);
		dynamicScreenShot("UploadedFile");
		System.out.println("File was uploaded");

	}

}
