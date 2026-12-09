package OrgTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.WebDriverUtility;

public class CreateContactWithDataTest {
    public static void main(String[] args) throws Throwable {
        FileUtility fLib = new FileUtility();
        ExcelUtility eLib = new ExcelUtility();
        JavaUtility jLib = new JavaUtility();
        WebDriverUtility wLib = new WebDriverUtility();

        String BROWSER = fLib.getDataFromPropertiesFile("browser");
        String URL = fLib.getDataFromPropertiesFile("url");
        String USERNAME = fLib.getDataFromPropertiesFile("username");
        String PASSWORD = fLib.getDataFromPropertiesFile("password");

        String lastName = eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber();
        String startDate = jLib.getSystemDateYYYYMMDD();
        String endDate = jLib.getRequiredDateYYYYMMDD(30);

        WebDriver driver = BROWSER.equals("chrome") ? new ChromeDriver()
                : BROWSER.equals("firefox") ? new FirefoxDriver() : new EdgeDriver();

        wLib.waitForPageToLoad(driver);
        driver.manage().window().maximize();
        driver.get(URL);

        // Login
        driver.findElement(By.name("user_name")).sendKeys(USERNAME);
        driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
        driver.findElement(By.id("submitButton")).click();

        // Create Contact with Support Dates
        driver.findElement(By.linkText("Contacts")).click();
        driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
        driver.findElement(By.name("lastname")).sendKeys(lastName);

        WebElement startField = driver.findElement(By.name("support_start_date"));
        startField.clear();
        startField.sendKeys(startDate);

        WebElement endField = driver.findElement(By.name("support_end_date"));
        endField.clear();
        endField.sendKeys(endDate);

        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        // Verify Support Start Date & End Date
        String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
        String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
        if (actStartDate.equals(startDate) && actEndDate.equals(endDate)) {
            System.out.println("Support dates (" + startDate + " to " + endDate + ") verified == PASS");
        } else {
            System.out.println("Support dates verification == FAIL");
        }

        // Logout & Close
        wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
        driver.findElement(By.linkText("Sign Out")).click();
        driver.quit();
    }
}