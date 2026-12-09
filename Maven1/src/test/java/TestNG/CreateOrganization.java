package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.object.HomePage;
import com.comcast.crm.object.LoginPage;

import GenericUtility.FileUtility;

public class CreateOrganization {
	@Parameters ("BROWSER")
	@Test (groups = {"ST", "RT"})
	public void createOrgWithName(@Optional String browser) throws Throwable{
		WebDriver driver = null;
		FileUtility flib = new FileUtility();
		if (browser == null || browser.isEmpty()) {
		browser = flib.getDataFromPropertiesFile("browser");
		}
		String url = flib.getDataFromPropertiesFile("url");
		String username = flib.getDataFromPropertiesFile("username");
		String password = flib.getDataFromPropertiesFile("password");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		
		else  {
			
		 driver = new ChromeDriver();
		}
		driver.get(url);
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp( username, password);
		
		HomePage hp = new HomePage(driver);
		boolean orgLinkVerify = hp.getOrgLink().isDisplayed();
		
		if(orgLinkVerify) {
			System.out.println("Organization link is present");
		}else{
			System.out.println("Organization link is not present");
		}
}
}
