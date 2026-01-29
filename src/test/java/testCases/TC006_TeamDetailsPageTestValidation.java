package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.TeamDetailsPage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC006_TeamDetailsPageTestValidation extends BaseTest {
    TopNavigation topNavigation;
    TeamDetailsPage teamDetailsPage;

    @BeforeMethod(alwaysRun = true)
    public void init()
    {
        topNavigation=new TopNavigation(driver);
        teamDetailsPage=new TeamDetailsPage(driver);
        topNavigation.goToTeamDetails();

    }

    @Test(priority = 1)
    public void topNavigationPresent()
    {
        logger.info("Validating Top Navigation Elements Presence in Team Details Page");
        if
        (topNavigation.isImagePresent()
                &&topNavigation.isVitalGuardTextLinkPresent()
                &&topNavigation.isHomeTextLinkPresent()
                &&topNavigation.isHeartPulseTextLinkPresent()
                &&topNavigation.isBloodPressureTextLinkPresent()
                &&topNavigation.isAgeFactorTextLinkPresent()
                &&topNavigation.isTeamDetailsTextLinkPresent())
        {
            logger.info("Successfully Validated Top Navigation Elements Presence");
            Assert.assertTrue(true);
        }
        else
        {
            logger.error("Top Navigation Elements Presence Validation Failed");
            Assert.fail();
        }
    }

    @Test(priority = 2,dependsOnMethods = "topNavigationPresent")
    public void teamDetailsPageElementsPresent()
    {
        logger.info("Validating Team Details Page Elements Presence");
        if
        (teamDetailsPage.isTeamDetailsHeadingPresent()
        &&teamDetailsPage.isTeamMembersListPresent())
        {
            logger.info("Successfully Validated Team Details Page Elements Presence");
            Assert.assertTrue(true);
        }
        else
        {
            logger.error("Team Details Page Elements Presence Validation Failed");
            Assert.fail();
        }
    }

    @Test(priority = 3,dependsOnMethods = "teamDetailsPageElementsPresent")
    public void isFieldsClickable()
    {
        logger.info("Validating Top Navigation Elements Clickability");
        try {
            topNavigation.goToHome();
            topNavigation.goToHeartPulse();
            topNavigation.goToBloodPressure();
            topNavigation.goToAgeFactor();
            topNavigation.goToTeamDetails();
            logger.info("Successfully Validated Top Navigation Elements Clickability");
            Assert.assertTrue(true);
        } catch (Exception e) {
            logger.error("Top Navigation Elements Clickability Validation Failed");
            Assert.fail();
        }
    }

}
