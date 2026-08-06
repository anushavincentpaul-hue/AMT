package com.crm.AddressManagementTool.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
 /**
  * This Class is a generic class used to fetch data from the property file and excel file
  */
public class FileUtilities 
{
	/**
	 * This method is a generic method used to get data from property file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String readDataFromproperty(String key) throws IOException 
	{
		FileInputStream fis = new FileInputStream(IpathConstant.PropertFile);
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}
	
	public String readDataFromExcelFile(String sheetname, int rownum, int cellValue) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream(IpathConstant.ExcelFile);
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rownum).getCell(cellValue).getStringCellValue();
		return data;
	}
}
