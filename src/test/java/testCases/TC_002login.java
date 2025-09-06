package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyaccountPage;
import testBase.BaseClass;

public class TC_002login extends BaseClass
{
@Test(groups = {"smoke"})
public void login()
{
	try 
	{
		logger.info("*** staring of test case login ***");
	HomePage hp1=new HomePage(driver);
	hp1.setUsername(p.getProperty("username"));
	hp1.setPassword(p.getProperty("password"));
	hp1.clicklogin();
	
	logger.info("*** validation of my account test case ***");
	
	MyaccountPage macc = new MyaccountPage(driver);
    boolean targetPage = macc.isMyaccountPageexist();
    boolean targetPage01= macc.isAccountServices();
 //   Assert.assertTrue(targetPage01,"adbs"); this is not running so using other
    Assert.assertEquals(targetPage01, "Welcome testuser43 testuser43");
    
 //   Assert.assertTrue(targetPage, "Welcome sf fs"); //we can use asset.true as well here
   
    logger.info("*** test case pass ***");
	} 
	catch (Exception e) 
	{
	// TODO: handle exception
		logger.info("*** test case fail ***");
	Assert.fail("Test case failed due to exception: " + e.getMessage());  //this one is not working for now will be checked by Satya
	
	logger.info("*** end of test case ***");
	
	}
	
}
}
