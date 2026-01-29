package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TeamDetailsPage extends BasePage{
    public TeamDetailsPage(WebDriver driver)
    {
        super(driver);

    }
    @FindBy(xpath="//footer/h3")
    WebElement heading;

    @FindBy(tagName = "ul")
    WebElement teamMembers;
    public boolean isTeamDetailsHeadingPresent(){
        return heading.isDisplayed();
    }
    public boolean isTeamMembersListPresent() {
        return teamMembers.isDisplayed();
    }
}
