package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.AgeFactorPage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC005_AgeFactorPageTestValidation extends BaseTest {
    TopNavigation topNavigation;
    AgeFactorPage ageFactorPage;
    @BeforeMethod(alwaysRun = true)
    public void init()
    {
        topNavigation=new TopNavigation(driver);
        ageFactorPage=new AgeFactorPage(driver);
        topNavigation.goToAgeFactor();
    }

    @Test(priority = 1)
    public void topNavigationPresent()
    {
        logger.info("Validating Top Navigation Elements Presence in Age Factor Page");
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
    public void ageFactorPageElementsPresent()
    {
        logger.info("Validating Age Factor Page Elements Presence");
        if(ageFactorPage.isAgeFactorHeadingPresent()
        &&ageFactorPage.isAgeParaPresent())
        {
            logger.info("Successfully Validated Age Factor Page Elements Presence");
            Assert.assertTrue(true);
        }
        else
        {
            logger.error("Age Factor Page Elements Presence Validation Failed");
            Assert.fail();
        }
    }

    @Test(priority = 3,dependsOnMethods = "ageFactorPageElementsPresent")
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
