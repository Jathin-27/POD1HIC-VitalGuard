package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.HeartPulsePage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC003_HeartPulsePageTestValidation extends BaseTest {
    HeartPulsePage heartPulsePage;
    TopNavigation topNavigation;
    @BeforeMethod(alwaysRun = true)
    public void init()
    {
         heartPulsePage=new HeartPulsePage(driver);
         topNavigation=new TopNavigation(driver);
         topNavigation.goToHeartPulse();
    }

    @Test(priority = 1)
    public void topNavigationPresent()
    {
        logger.info("Validating Top Navigation Elements Presence in Heart Pulse Page");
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
    @Test
    public void heartPulseInformationPresent()
    {
        logger.info("Validating Heart Pulse Page Elements Presence");
        if (heartPulsePage.isHeartPulseHeadingPresent()
                &&heartPulsePage.isHeartPulseInfoPresent()
                &&heartPulsePage.isHeartPulseImagePresent())
        {
            logger.info("Successfully Validated Heart Pulse Page Elements Presence");
            Assert.assertTrue(true);
        }
        else
        {
            logger.error("Heart Pulse Page Elements Presence Validation Failed");
            Assert.fail();
        }
    }
    @Test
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
