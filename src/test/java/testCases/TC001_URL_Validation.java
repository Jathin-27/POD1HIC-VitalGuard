package testCases;

import io.reactivex.rxjava3.internal.operators.observable.BlockingObservableLatest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

public class TC001_URL_Validation extends BaseTest {

    HomePage homePage;
    TopNavigation topNavigation;

    @BeforeMethod(alwaysRun = true)
    public void setup()
    {
        homePage=new HomePage(driver);
        topNavigation=new TopNavigation(driver);
    }

    @Test(priority = 1)
    public void URLMatches() {
        logger.info("Starting URL Validation Test Case");
        try {
            String currentUrl=driver.getCurrentUrl();
            logger.info("Validating URL of the Application");
            assert currentUrl.equals("https://hackvyatharth.github.io/Vitalguard_Team_Vanguardians/");
        }
        catch (Exception e)
        {
            logger.error("URL did not match");
            Assert.fail(e.getMessage());
        }
    }
    @Test(priority = 2,dependsOnMethods = "URLMatches")
    public void titleMatches()
    {
        logger.info("Starting Title Validation Test Case");
        try {
            String currentTitle=driver.getTitle();
            logger.info("Validating Tiltle of the Application");
            assert currentTitle.equals("VitalGuard");
        }
        catch (Exception e)
        {
            logger.error("Title did not match");
            Assert.fail(e.getMessage());
        }

    }
}
