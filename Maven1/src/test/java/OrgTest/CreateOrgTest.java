package OrgTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.object.CreatingNewOrganisationPage;
import com.comcast.crm.object.HomePage;
import com.comcast.crm.object.LoginPage;
import com.comcast.crm.object.OrganizationInfoPage;
import com.comcast.crm.object.OrganizationsPage;

import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.UtilityClassObject;
import GenericUtility.WebDriverUtility;

public class CreateOrgTest {

	@Test
	public void createOrgTest() throws Throwable {

		// Create Utility objects
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		// Read test data
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String orgName = eLib.getDataFromExcel("org", 1, 2) + "_" + jLib.getRandomNumber();

		// Launch browser
		WebDriver driver;
		if ("chrome".equalsIgnoreCase(BROWSER)) {
			driver = new ChromeDriver();
		} else if ("edge".equalsIgnoreCase(BROWSER)) {
			driver = new EdgeDriver();
		} else if ("firefox".equalsIgnoreCase(BROWSER)) {
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Unsupported browser in properties file: " + BROWSER);
		}
		UtilityClassObject.setDriver(driver);

		try {
			driver.manage().window().maximize();
			wLib.waitForPageToLoad(driver);
			driver.get(URL);

			// 1. LoginPage
			LoginPage lp = new LoginPage(driver);
			lp.loginToApp(USERNAME, PASSWORD);

			// 2. HomePage
			HomePage hp = new HomePage(driver);
			hp.getOrgLink().click();

			// 3. OrganizationsPage
			OrganizationsPage op = new OrganizationsPage(driver);
			op.getCreateNewOrgBtn().click();

			// 4. CreatingNewOrganisationPage
			CreatingNewOrganisationPage cnop = new CreatingNewOrganisationPage(driver);
			cnop.getOrgNameEdt().sendKeys(orgName);
			cnop.getSaveBtn().click();

			// 5. OrganizationInfoPage (Verification)
			OrganizationInfoPage oip = new OrganizationInfoPage(driver);
			String actOrgName = oip.getHeaderMsg().getText();
			Assert.assertTrue(actOrgName.contains(orgName),
					"Expected '" + orgName + "' in header, but got: " + actOrgName);
			System.out.println(orgName + " is created ==> PASS");

			// Logout
			hp.logout(driver);
		} finally {
			driver.quit();
		}
	}
}