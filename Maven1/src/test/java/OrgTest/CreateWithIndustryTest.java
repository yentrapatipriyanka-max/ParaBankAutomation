package OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

public class CreateWithIndustryTest {

	@Test
	public void createWithIndustryTest() throws Throwable {
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		// Match the exact key casing used in your properties file (e.g., "Browser"/"browser" and "URL"/"url")
		String BROWSER = fLib.getDataFromPropertiesFile("Browser");
		String URL = fLib.getDataFromPropertiesFile("URL");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		String orgName = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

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

			// Create Organization with Industry
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgName);

			WebElement indDropdown = driver.findElement(By.name("industry"));
			wLib.select(indDropdown, industry);

			WebElement typeDropdown = driver.findElement(By.name("accounttype"));
			wLib.select(typeDropdown, type);

			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			// Verify Industry
			String actIndustry = driver.findElement(By.id("dtlview_Industry")).getText().trim();
			Assert.assertEquals(actIndustry, industry, "Industry value mismatch");
			System.out.println(industry + " is verified == PASS");

			// Logout
			wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
			driver.findElement(By.linkText("Sign Out")).click();
		} finally {
			driver.quit();
		}
	}
}