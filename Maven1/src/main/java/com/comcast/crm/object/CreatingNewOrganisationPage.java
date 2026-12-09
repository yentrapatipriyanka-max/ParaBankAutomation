package com.comcast.crm.object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganisationPage {

    @FindBy(name = "accountname")
    private WebElement orgNameEdt;

    @FindBy(name = "industry")
    private WebElement industryDD;

    @FindBy(id = "phone")
    private WebElement phoneEdt;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    public CreatingNewOrganisationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement getOrgNameEdt() {
        return orgNameEdt;
    }

    public WebElement getIndustryDD() {
        return industryDD;
    }

    public WebElement getPhoneEdt() {
        return phoneEdt;
    }

    public WebElement getSaveBtn() {
        return saveBtn;
    }

    // Overloaded Business Methods
    public void createOrg(String orgName) {
        orgNameEdt.sendKeys(orgName);
        saveBtn.click();
    }

    public void createOrg(String orgName, String industry) {
        orgNameEdt.sendKeys(orgName);
        Select sel = new Select(industryDD);
        sel.selectByVisibleText(industry.trim());
        saveBtn.click();
    }

    public void createOrgWithPhone(String orgName, String phone) {
        orgNameEdt.sendKeys(orgName);
        phoneEdt.sendKeys(phone);
        saveBtn.click();
    }
}

