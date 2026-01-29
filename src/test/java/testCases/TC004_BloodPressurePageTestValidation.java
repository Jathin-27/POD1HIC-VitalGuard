package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.BloodPressurePage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC004_BloodPressurePageTestValidation extends BaseTest {
    TopNavigation topNavigation;
    BloodPressurePage bloodPressurePage;
    @BeforeMethod(alwaysRun = true)
    public void init()
    {
        bloodPressurePage=new BloodPressurePage(driver);
        topNavigation=new TopNavigation(driver);
        topNavigation.goToBloodPressure();
    }
    @Test(priority = 1)
    public void topNavigationPresent()
    {
        logger.info("Validating Top Navigation Elements Presence in Blood Pressure Page");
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
    public void bloodPageElementsPresent()
    {
        logger.info("Validating Blood Pressure Page Elements Presence");
        if(bloodPressurePage.isBloodPressureHeadingPresent()
        &&bloodPressurePage.isBloodPressureInfoPresent())
        {
            logger.info("Successfully Validated Blood Pressure Page Elements Presence");
            Assert.assertTrue(true);
        }
        else
        {
            logger.error("Blood Pressure Page Elements Presence Validation Failed");
            Assert.fail();
        }
    }

    @Test(priority = 3,dependsOnMethods = "bloodPageElementsPresent")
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
