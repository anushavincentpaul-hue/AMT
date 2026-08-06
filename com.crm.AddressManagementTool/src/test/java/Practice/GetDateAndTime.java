package Practice;


import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.testng.annotations.Test;

public class GetDateAndTime
{
	@Test
	public void getTime()
	{
		Calendar c = Calendar.getInstance();
		java.util.Date date = c.getTime();
		System.out.println(date);
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
		String UpdatedDateAndTime=sdf.format(date);
		System.out.println(UpdatedDateAndTime);
	}
}
