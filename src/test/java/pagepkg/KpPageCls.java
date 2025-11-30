package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpPageCls {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/header/div[1]/div/a[1]")
	WebElement logMain;
	
	@FindBy(id="ulogin")
	WebElement userNm;
	
	@FindBy(id="upass")
	WebElement pass;
	
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement logbtn;
	
	public KpPageCls(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void logMainclk()
	{
		logMain.click();
	}
	
	public void enterText(String email, String passwrd)
	{
		userNm.sendKeys(email);
		pass.sendKeys(passwrd);
	}
	
	public void loginclk()
	{
		logbtn.click();
	}

}
