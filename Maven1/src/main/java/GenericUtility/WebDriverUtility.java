package GenericUtility;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
    public void waitForPageToLoad(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public void waitForElementPresent(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void switchToTabOnURL(WebDriver driver, String partialURL) {
        Set<String> set = driver.getWindowHandles();
        for (String windowId : set) {
            driver.switchTo().window(windowId);
            String actUrl = driver.getCurrentUrl();
            if (actUrl.contains(partialURL)) {
                break;
            }
        }
    }

    public void switchToTabOnTitle(WebDriver driver, String partialTitle) {
        Set<String> set = driver.getWindowHandles();
        for (String windowId : set) {
            driver.switchTo().window(windowId);
            String actTitle = driver.getTitle();
            if (actTitle.contains(partialTitle)) {
                break;
            }
        }
    }

    public void select(WebElement element, String text) {
        Select sel = new Select(element);
        sel.selectByVisibleText(text);
    }

    public void select(WebElement element, int index) {
        Select sel = new Select(element);
        sel.selectByIndex(index);
    }

    public void mouseMoveOnElement(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }

	public void launchTheBrowser(String browser) {

		
	}
}