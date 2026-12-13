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

public class CreateWithContactTest {

	@Test
	public void createWithContactTest() throws Throwable {
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		String lastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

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

			// Create Contact
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			driver.findElement(By.name("lastname")).sendKeys(lastName);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			// Verify Contact Last Name
			String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText().trim();
			Assert.assertEquals(actLastName, lastName, "Contact last name mismatch");
			System.out.println(lastName + " is verified == PASS");

			// Logout
			wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
			driver.findElement(By.linkText("Sign Out")).click();
		} finally {
			driver.quit();
		}
	}
}