package OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.UtilityClassObject;
import GenericUtility.WebDriverUtility;

public class CreateWithPhoneNumberTest {

	@Test
	public void createWithPhoneNumberTest() throws Throwable {
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		String orgName = eLib.getDataFromExcel("org", 7, 2) + jLib.getRandomNumber();
		String phoneNumber = eLib.getDataFromExcel("org", 7, 3);

		WebDriver driver = "chrome".equalsIgnoreCase(BROWSER) ? new ChromeDriver()
				: "firefox".equalsIgnoreCase(BROWSER) ? new FirefoxDriver() : new EdgeDriver();
		UtilityClassObject.setDriver(driver);

		try {
			wLib.waitForPageToLoad(driver);
			driver.manage().window().maximize();
			driver.get(URL);

			// Login
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();

			// Create Organization with Phone Number
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgName);
			driver.findElement(By.id("phone")).sendKeys(phoneNumber);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			// Verify Phone Number
			String actPhone = driver.findElement(By.id("dtlview_Phone")).getText().trim();
			Assert.assertEquals(actPhone, phoneNumber, "Phone number mismatch");
			System.out.println(phoneNumber + " is verified == PASS");

			// Logout
			wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
			driver.findElement(By.linkText("Sign Out")).click();
		} finally {
			driver.quit();
		}
	}
}