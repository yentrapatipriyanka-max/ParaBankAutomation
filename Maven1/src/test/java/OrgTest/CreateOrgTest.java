package OrgTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import com.comcast.crm.object.CreatingNewOrganisationPage;
import com.comcast.crm.object.HomePage;
import com.comcast.crm.object.LoginPage;
import com.comcast.crm.object.OrganizationInfoPage;
import com.comcast.crm.object.OrganizationsPage;

import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;

public class CreateOrgTest {

    public static void main(String[] args) throws Throwable {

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
        WebDriver driver = null;
        if (BROWSER.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        wLib.waitForPageToLoad(driver);
        driver.get(URL);

        // --- CALLING YOUR POM CLASSES ---

        // 1. LoginPage
        LoginPage lp = new LoginPage(driver);
        lp.loginToApp(USERNAME, PASSWORD);

        // 2. HomePage
        HomePage hp = new HomePage(driver);
        hp.getOrgLink().click();

        // 3. OrganizationsPage
        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        // 4. CreatingNewORganizationPage
        CreatingNewOrganisationPage cnop = new CreatingNewOrganisationPage(driver);
        cnop.getOrgNameEdt().sendKeys(orgName);
        cnop.getSaveBtn().click();
        // (Or if you added a business method: cnop.createOrg(orgName);)

        // 5. OrganizationInfoPage (Verification)
        OrganizationInfoPage oip = new OrganizationInfoPage(driver);
        String actOrgName = oip.getHeaderMsg().getText();

        if (actOrgName.contains(orgName)) {
            System.out.println(orgName + " is created ==> PASS");
        } else {
            System.out.println(orgName + " is NOT created ==> FAIL");
        }

        // Logout & Close
        hp.logout(driver);
        driver.quit();
    }
}
