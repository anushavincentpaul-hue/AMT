package com.crm.AddressManagementTool.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility 
{
	public String getDateAndTime(String pattern)
	{
			Calendar c = Calendar.getInstance();
			Date date = c.getTime();		
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			String UpdatedDateAndTime=sdf.format(date);
			return UpdatedDateAndTime;
	}
	
	public int getRandomeNumber()
	{
		Random r = new Random();
		int value=r.nextInt(10);
		return value;
	}
}

