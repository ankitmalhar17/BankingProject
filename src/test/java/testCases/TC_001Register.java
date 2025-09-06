package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001Register extends BaseClass{
	
	@Test(priority = 2, groups =  {"sanity"})
	public void register()
	{
		logger.info("*** starting of test cases ***");
		logger.info("*** started register test cases ***");
			HomePage hp=new HomePage(driver);
			hp.clickRegister();
			
			RegisterPage rp=new RegisterPage(driver);
			rp.firstName("ank");
			rp.lastName("mal");
			rp.addressName("pkl");
			rp.cityName("pkl");
			rp.stateName("hr");
			rp.zipcodeNum("134112");
			rp.phoneNum("9876543210");
			rp.ssnName("123456");
			rp.usernameName("ank");
			rp.custPass("Automatic1");
			rp.confPass("Automatic1");
			rp.clickRegister();
		
			logger.info("*** end of register test cases ***");
			
			
	}
	
	@Test(priority = 1, groups =  {"sanity"})
	public void register01()  //negative testcase
	{
		logger.info("*** starting of test cases ***");
		logger.info("*** started register test cases ***");
			HomePage hp=new HomePage(driver);
			hp.clickRegister();
			
			RegisterPage rp=new RegisterPage(driver);
			rp.firstName("anki");
			rp.lastName("mal");
			rp.addressName("");  //left this blank
			rp.cityName("pkl");
			rp.stateName("hr");
			rp.zipcodeNum("134112");
			rp.phoneNum("9876543210");
			rp.ssnName("123456");
			rp.usernameName("anki");
			rp.custPass("Automatic1");
			rp.confPass("Automatic1");
			rp.clickRegister();
		
			logger.info("*** end of register test cases ***");
			
			
	}

}
