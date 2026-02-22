package com.ninza.hrm.genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	String path ="./configEnviData/configEnviData.properties";
	
	public String getDataFromProperties(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream(path);
		Properties p = new Properties();
		p.load(fis);
		String data= p.getProperty(key);
		
		return data;
	}

}
