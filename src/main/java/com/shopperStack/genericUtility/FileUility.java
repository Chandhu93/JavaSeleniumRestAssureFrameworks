package com.shopperStack.genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class FileUility {
	
	@Test
	public String getDataFromProperties(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/shoppersStackTestData.properties");
		Properties p = new Properties();
		p.load(fis);
		return p.getProperty(key);
	}
	
}
