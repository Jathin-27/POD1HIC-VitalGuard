package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HeartPulsePage extends BasePage{
    public HeartPulsePage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath="//div[@class='heading']//h2[contains(text(),'heart rate?')]")
    WebElement heartPulseHeading;

    @FindBy(xpath="//div[@class='agepara']//h4")
    WebElement heartPulseSubHeading;

    @FindBy(xpath="//div[@class='agepara' and contains(normalize-space(),'A healthy heart')] ")
    WebElement heartPulseInfo;

    @FindBy(xpath="//div[@class='agepara']//img")
    WebElement heartPulseTableImage;
    public boolean isHeartPulseHeadingPresent(){
        return heartPulseHeading.isDisplayed();
    }
    public boolean isHeartPulseSubHeadingPresent() {
        return heartPulseSubHeading.isDisplayed();
    }
    public boolean isHeartPulseInfoPresent() {
        return heartPulseInfo.isDisplayed();
    }
    public boolean isHeartPulseImagePresent() {
        return heartPulseTableImage.isDisplayed();
    }
}
