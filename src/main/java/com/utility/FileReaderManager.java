package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

import com.google.common.collect.DiscreteDomain;

public class FileReaderManager {

	private static FileInputStream fileInputStream;
	private static Properties property;

	private static void setUpProperty() {
		File file = new File(
				"D:\\Greens vadapalani\\GreensWorksSpace\\Maven_Project\\src\\main\\resources\\TestData.Properties");

		try {

			fileInputStream = new FileInputStream(file);
			property = new Properties();
			property.load(fileInputStream);

		} catch (FileNotFoundException e) {
			Assert.fail("ERROR : OCCURE DURING FILE LOADING");
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING FILE READING");
		}

	}

	public static String getDataProperty(String dataName) {

		setUpProperty();
		String dataValue = property.getProperty(dataName);
		return dataValue;

	}

	/*
	 * public static void main(String[] args) {
	 * System.out.println(getDataProperty("url")); }
	 */

}
