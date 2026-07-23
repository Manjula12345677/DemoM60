package demo;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FruitsTest {
	@Test(groups = "smoke")
	public void grapes()
	{
		Reporter.log("green in colour", true);
	}
	
	@Test(groups = "smoke")
	public void oranges()
	{
		Reporter.log("orange in colour", true);
	}
	
	

}
