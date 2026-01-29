package testCases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.CalculationForm;
import pageObjects.HomePage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

import java.time.Duration;

public class TC007_CalculatorFormValidation extends BaseTest {


    TopNavigation topNavigation;
    HomePage homePage;
    CalculationForm calculationForm;

    @BeforeMethod(alwaysRun = true) // ensures setup runs even when filtering by groups
    public void initPages() {
        topNavigation = new TopNavigation(driver);
        homePage = new HomePage(driver);
        calculationForm = new CalculationForm(driver);
        topNavigation.goToHome();
    }
    @Test(priority = 1)
    public void isCalculatorFormPresent() {
        logger.info("TC007_CalculatorValidationTest - Starting test: isCalculatorFormPresent");
        boolean calcFormPresent = calculationForm.isCalculatorFormPresent();
        Assert.assertTrue(calcFormPresent, "Calculator form not present");
    }

    @Test(priority = 2,dependsOnMethods = "isCalculatorFormPresent")
    public void hasCalculatorFieldsAndWorking() {
        logger.info("TC007_CalculatorValidationTest - Starting test: hasCalculatorFieldsAndWorking");
        boolean calculatorFieldsAndWorking = calculationForm.hasCalculatorFieldsAndWorking();
        Assert.assertTrue(calculatorFieldsAndWorking, "Calculator fields not working");
    }

    @Test(priority = 3,dependsOnMethods = "hasCalculatorFieldsAndWorking", dataProvider = "dp",
    dataProviderClass = utils.MainDataProvider.class)
    public void setDataAndCalculate(String age, String pulse, String bp,
                                    String testType, String testResult) {

        logger.info("TC007_CalculatorValidationTest - Starting test: setDataAndCalculate");

        // Enter inputs
        try {
            logger.info("Entering Age: " + age);
            calculationForm.enterAge(age);

            logger.info("Entering Pulse Rate: " + pulse);
            calculationForm.enterPulse(pulse);

            logger.info("Entering Blood Pressure: " + bp);
            calculationForm.enterBloodPressure(bp);
        } catch (Exception ex) {
            logger.error("Exception while entering input values: " + ex.getMessage());
        }

        String type = testType.toLowerCase();
        SoftAssert sa = new SoftAssert();

        // Trigger calculation
        logger.info("Clicking Calculate button");
        calculationForm.clickCalculate();

        // Alert handling
        Alert alert = null;
        try {
            logger.info("Waiting for alert presence (3 seconds)");
            alert = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.alertIsPresent());
        } catch (TimeoutException ignored) {
            logger.error("No alert appeared within timeout");
        }

        boolean validInputs = type.equalsIgnoreCase("positive");
        boolean invalidInputs = type.equalsIgnoreCase("negative");

        if (alert != null) {
            logger.info("Alert appeared. Accepting alert.");
            alert.accept();
            if (invalidInputs) {
                logger.info("Alert appeared for invalid inputs as expected");
                sa.assertTrue(true, "Invalid inputs are generating alerts");
            } else if (validInputs) {
                logger.error("Unexpected alert for valid inputs");
                sa.fail("Valid inputs are generating alerts");
            } else {
                logger.error("Unrecognized test type: " + testType);
                sa.fail("Unrecognized test type led to alert handling ambiguity");
            }
        } else {
            logger.info("No alert appeared. Verifying navigation result.");
            String currUrl = driver.getCurrentUrl();
            String resultUrl = "https://hackvyatharth.github.io/Vitalguard_Team_Vanguardians/result.html";
            logger.info("Current URL: " + currUrl);

            if (validInputs) {
                logger.info("Expecting navigation to result page for valid inputs");
                boolean navigated = currUrl.equals(resultUrl);
                if (navigated) {
                    logger.info("Navigation to result page succeeded for valid inputs");
                    sa.assertTrue(true, "Valid inputs navigated to the result page");
                    logger.info("Navigating back to the previous page");
                    driver.navigate().back();
                } else {
                    logger.error("Navigation to result page failed for valid inputs");
                    sa.fail("Valid inputs did not navigate to the result page");
                }
            } else if (invalidInputs) {
                logger.info("Expecting no navigation to result page for invalid inputs");
                boolean navigated = currUrl.equals(resultUrl);
                if (navigated) {
                    logger.error("Unexpected navigation to result page for invalid inputs");
                    sa.fail("Invalid inputs navigated to the result page");
                    logger.info("Navigating back to the previous page");
                    driver.navigate().back();
                } else {
                    logger.info("No navigation occurred for invalid inputs as expected");
                    sa.assertTrue(true, "Invalid inputs did not navigate to the result page");
                }
            } else {
                logger.error("Unrecognized test type: " + testType);
                sa.fail("Unrecognized test type: " + testType);
            }
        }
        sa.assertAll();
    }
}
