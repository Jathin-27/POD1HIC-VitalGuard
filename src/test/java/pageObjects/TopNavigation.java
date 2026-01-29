package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TopNavigation extends BasePage{
    public TopNavigation(WebDriver driver)
    {
        super(driver);
    }
    @FindBy(xpath="//div[@class='logo']//img")
    WebElement logo;

    @FindBy(xpath = "//div[@class='logo']//a")
    WebElement logoText;

    @FindBy(xpath = "//div[@class='nav-links']/a[text()='Home']")
    WebElement homeField;

    @FindBy(xpath="//div[@class='nav-links']/a[text()='Heart Pulse']")
    WebElement heartPulseField;

    @FindBy(xpath="//div[@class='nav-links']/a[text()='Blood Pressure']")
    WebElement bloodPressureField;

    @FindBy(xpath="//div[@class='nav-links']/a[text()='Age Factor']")
    WebElement ageFactorField;

    @FindBy(xpath="//div[@class='nav-links']/a[text()='Team Details']")
    WebElement teamDetailsField;



    public boolean isImagePresent(){
        return logo.isDisplayed();
    }
    public boolean isVitalGuardTextLinkPresent(){
        return logoText.isDisplayed();
    }
    public boolean isHomeTextLinkPresent(){
        return homeField.isDisplayed();
    }
    public boolean isHeartPulseTextLinkPresent() {
        return heartPulseField.isDisplayed();
    }
    public boolean isAgeFactorTextLinkPresent() {
        return ageFactorField.isDisplayed();
    }
    public boolean isTeamDetailsTextLinkPresent() {
        return teamDetailsField.isDisplayed();
    }
    public boolean isBloodPressureTextLinkPresent() {
        return bloodPressureField.isDisplayed();
    }
    public void goToHome() {
        homeField.click();
    }
    public void goToHeartPulse() {
        heartPulseField.click();
    }
    public void goToAgeFactor() {
        ageFactorField.click();

    }
    public void goToBloodPressure() {
        bloodPressureField.click();
    }
    public void goToTeamDetails() {
        teamDetailsField.click();
    }
    public void goToVitalGuardHomePage() {
        logoText.click();
    }
    public boolean headerIsPresent() {
        return isImagePresent()&&
        isVitalGuardTextLinkPresent()&&
        isHomeTextLinkPresent()&&
        isHeartPulseTextLinkPresent()&&
        isBloodPressureTextLinkPresent()&&
        isAgeFactorTextLinkPresent()&&
        isTeamDetailsTextLinkPresent();
    }
}
