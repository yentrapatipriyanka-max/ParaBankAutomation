package OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;

public class CreateWithPhoneNumberTest {
    public static void main(String[] args) throws Throwable {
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

        WebDriver driver = BROWSER.equals("chrome") ? new ChromeDriver()
                : BROWSER.equals("firefox") ? new FirefoxDriver() : new EdgeDriver();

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
        String actPhone = driver.findElement(By.id("dtlview_Phone")).getText();
        if (actPhone.equals(phoneNumber)) {
            System.out.println(phoneNumber + " is verified == PASS");
        } else {
            System.out.println(phoneNumber + " is not verified == FAIL");
        }

        // Logout & Close
        wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
        driver.findElement(By.linkText("Sign Out")).click();
        driver.quit();
    }
}