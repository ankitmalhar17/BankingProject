package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyaccountPage extends BasePage
{

	public MyaccountPage(WebDriver driver)
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//p[@class='smallText']") // //p[@class='smallText']
    WebElement msgheading;
   
   @FindBy(xpath="//a[normalize-space()='Log Out']") 
   WebElement btnlogout;
   
   public void clicklogout()
   {
	   btnlogout.click();
   }
   
   public boolean isMyaccountPageexist()
   {
	   try 
	   {
		   return(msgheading.isDisplayed()); 
	   }
	   catch(Exception e)
	   {
		   return false;
	   }

   }
   @FindBy(xpath="//h2[normalize-space()='Account Services']")
   WebElement txt_accountser;
   
   public boolean isAccountServices()
   {
	   try 
	   {
		   return(txt_accountser.isDisplayed());	
	   }
	   catch (Exception e) 
	   {
		// TODO: handle exception
		return false;
	   }
   }
   }

