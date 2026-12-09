package com.comcast.crm.object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

    @FindBy(className = "dvHeaderText")
    private WebElement headerMsg;

    @FindBy(id = "dtlview_Industry")
    private WebElement industryInfo;

    @FindBy(id = "dtlview_Phone")
    private WebElement phoneInfo;

    public OrganizationInfoPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement getHeaderMsg() {
        return headerMsg;
    }

    public WebElement getIndustryInfo() {
        return industryInfo;
    }

    public WebElement getPhoneInfo() {
        return phoneInfo;
    }

	public void navigateToCreate() {

		
	}
}

