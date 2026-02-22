package com.ninza.hrm.genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	static String filePath="";
	
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis  = new FileInputStream(filePath);
		Workbook wb= WorkbookFactory.create(fis);
		int rowCount= wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
	}
	
	public String getDataFromExcel(String sheetName, int row, int cell) throws Exception {
		FileInputStream fis = new FileInputStream(filePath);
		Workbook wb =  WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		return data;
	}
	
	public void setDataBackToExcel(String sheetName, int row, int cell, String data) throws Exception {
		FileInputStream fis = new FileInputStream(filePath);
		Workbook wb =  WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(row).getCell(cell).setCellValue(data);
		FileOutputStream fos = new FileOutputStream(filePath);
		wb.write(fos);
		wb.close();
	}

}
