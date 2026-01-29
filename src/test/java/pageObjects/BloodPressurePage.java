package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BloodPressurePage extends BasePage{

    public BloodPressurePage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath = "//div[@class='heading']/h2[contains(text(),'Blood Pressure')]")
    WebElement bloodPressureHeading;

    @FindBy(xpath = " //div[@class='agepara' and  contains(normalize-space(),'Abnormal blood pressure and an aging population')]")
    WebElement bloodPressureInfo;


    public boolean isBloodPressureHeadingPresent(){
        return bloodPressureHeading.isDisplayed();
    }
    public boolean isBloodPressureInfoPresent() {
        return bloodPressureInfo.isDisplayed();
    }
}
