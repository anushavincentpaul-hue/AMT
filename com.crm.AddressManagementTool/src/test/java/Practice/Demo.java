package Practice;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.AddressManagementTool.GenericLibrary.BaseClass;
import com.crm.AddressManagementTool.GenericLibrary.ListenerImplimentation;



@Listeners(ListenerImplimentation.class)
public class  Demo extends BaseClass
{
	@Test
	public void demo()
	{
		Assert.fail();
	}
	@Test
	public void demojava()
	{
		Assert.fail();
	}
}

