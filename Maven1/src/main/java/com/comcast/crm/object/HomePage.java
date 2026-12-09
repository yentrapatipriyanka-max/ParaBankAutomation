package com.comcast.crm.object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    @FindBy(linkText = "Organizations")
    private WebElement orgLink;

    @FindBy(linkText = "Contacts")
    private WebElement contactLink;

    @FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
    private WebElement adminImg;

    @FindBy(linkText = "Sign Out")
    private WebElement signOutLink;

    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement getOrgLink() {
        return orgLink;
    }

    public WebElement getContactLink() {
        return contactLink;
    }

    public WebElement getAdminImg() {
        return adminImg;
    }

    public WebElement getSignOutLink() {
        return signOutLink;
    }

    // Business Method
    public void logout(WebDriver driver) {
        Actions act = new Actions(driver);
        act.moveToElement(adminImg).perform();
        signOutLink.click();
    }
}