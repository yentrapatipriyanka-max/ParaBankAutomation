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

public class CreateWithContactTest {
    public static void main(String[] args) throws Throwable {
        FileUtility fLib = new FileUtility();
        ExcelUtility eLib = new ExcelUtility();
        JavaUtility jLib = new JavaUtility();
        WebDriverUtility wLib = new WebDriverUtility();

        String BROWSER = fLib.getDataFromPropertiesFile("browser");
        String URL = fLib.getDataFromPropertiesFile("url");
        String USERNAME = fLib.getDataFromPropertiesFile("username");
        String PASSWORD = fLib.getDataFromPropertiesFile("password");

        String lastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

        WebDriver driver = BROWSER.equals("chrome") ? new ChromeDriver()
                : BROWSER.equals("firefox") ? new FirefoxDriver() : new EdgeDriver();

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
        String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
        if (actLastName.equals(lastName)) {
            System.out.println(lastName + " is verified == PASS");
        } else {
            System.out.println(lastName + " is not verified == FAIL");
        }

        // Logout & Close
        wLib.mouseMoveOnElement(driver, driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
        driver.findElement(By.linkText("Sign Out")).click();
        driver.quit();
    }
}