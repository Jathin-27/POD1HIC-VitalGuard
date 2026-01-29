package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.CalculationForm;
import pageObjects.HomePage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC002_HomePageTestValidation extends BaseTest {
    HomePage homePage;
    TopNavigation topNavigation;
    CalculationForm calculationForm;
    @BeforeMethod(alwaysRun = true)
    public void init()
    {
        homePage=new HomePage(driver);
        topNavigation=new TopNavigation(driver);
        calculationForm=new CalculationForm(driver);
        topNavigation.goToHome();
    }
    @Test(priority = 1)
    public void topNavigationPresent()
    {
        logger.info("TC001_HomePageValidationTest-Validating Top Navigation Elements Presence");
        if
        (topNavigation.isImagePresent()
        &&topNavigation.isVitalGuardTextLinkPresent()
        &&topNavigation.isHomeTextLinkPresent()
        &&topNavigation.isHeartPulseTextLinkPresent()
        &&topNavigation.isBloodPressureTextLinkPresent()
        &&topNavigation.isAgeFactorTextLinkPresent()
        &&topNavigation.isTeamDetailsTextLinkPresent())
        {
            Assert.assertTrue(true);
            logger.info("Successfully Validated Top Navigation Elements Presence in Home Page");
        }
        else
        {
            logger.error("Top Navigation Elements Presence Validation Failed");
            Assert.fail();
        }
    }
    @Test(priority = 2,dependsOnMethods ={"topNavigationPresent"} )
    public void homePageElementsPresent()
    {
        logger.info("TC001_HomePageValidationTest - Validating Home Page Elements Presence");
        if
        (homePage.isLeftImageVisible()
        &&calculationForm.isCalculatorFormPresent())
        {

            Assert.assertTrue(true);
            logger.info("Successfully Validated Home Page Elements Presence");
        }
        else
        {
            logger.error("Home Page Elements Presence Validation Failed");
            Assert.fail();
        }
    }
    @Test(priority = 3,dependsOnMethods ={"homePageElementsPresent"} )
    public void isFieldsClickable()
    {
        logger.info("TC001_HomePageValidationTest - Validating Top Navigation Elements Clickability");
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
