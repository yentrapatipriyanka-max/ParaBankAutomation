package OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.UtilityClassObject;
import GenericUtility.WebDriverUtility;

public class CreateContactWithOrgTest {

	@Test
	public void createContactWithOrgTest() throws Throwable {
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		String orgName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3) + jLib.getRandomNumber();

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

			// Pre-condition: Create Organization first
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgName);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			// Wait for Organization header to confirm save before navigating
			WebElement orgHeader = new WebDriverWait(driver, java.time.Duration.ofSeconds(15))
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='dvHeaderText']")));
			wLib.waitForElementPresent(driver, orgHeader);

			// Navigate to Contacts & Create Contact linked to Organization
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			driver.findElement(By.name("lastname")).sendKeys(contactLastName);

			// Click '+' lookup icon next to Organization Name
			driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();

			// Switch to Child Organization Popup Window
			wLib.switchToTabOnURL(driver, "module=Accounts");
			driver.findElement(By.name("search_text")).sendKeys(orgName);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();

			// Switch back to Parent Contact Window
			wLib.switchToTabOnURL(driver, "Contacts&action");
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

			// Verify Contact Header & Linked Organization Name
			String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
			Assert.assertTrue(headerInfo.contains(contactLastName),
					"Expected contact last name '" + contactLastName + "' in header: " + headerInfo);
			Assert.assertEquals(actOrgName.trim(), orgName, "Linked organization name mismatch");
			System.out.println(contactLastName + " with " + orgName + " verified == PASS");

			// Logout
			wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
			driver.findElement(By.linkText("Sign Out")).click();
		} finally {
			driver.quit();
		}
	}
}