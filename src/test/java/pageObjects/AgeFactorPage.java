package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AgeFactorPage extends BasePage{
    public AgeFactorPage(WebDriver driver)
    {
        super(driver);
    }
    @FindBy(xpath="//div[@class='heading']/h2[contains(text(),'Common Health Conditions associated with ageing!')]")
    WebElement ageFactorHeading;

    @FindBy(xpath="//div[@class='agepara' and  contains(normalize-space(),'Common conditions in older age include hearing loss')]")
    WebElement agePara;

    public boolean isAgeFactorHeadingPresent(){
        return ageFactorHeading.isDisplayed();
    }
    public boolean isAgeParaPresent(){
        return agePara.isDisplayed();
    }
}
