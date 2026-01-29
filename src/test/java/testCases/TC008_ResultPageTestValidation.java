package testCases;

import lombok.extern.flogger.Flogger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.CalculationForm;
import pageObjects.ResultPage;
import pageObjects.TopNavigation;
import testBase.BaseTest;

import java.time.Duration;

public class TC008_ResultPageTestValidation extends BaseTest {

        ResultPage resultPage;
        TopNavigation topNavigation;
        CalculationForm calculationForm;

        @BeforeMethod(alwaysRun = true) // ensures setup runs even when filtering by groups
        public void initPages() {
            topNavigation  = new TopNavigation(driver);
            resultPage = new ResultPage(driver);
            calculationForm = new CalculationForm(driver);
        }

        @Test(priority = 1)
        public void isCalculatorFormPresent() {
            logger.info("TC008_ResultPageValidationTest- Starting test: isCalculatorFormPresent");
            boolean calcFormPresent = calculationForm.isCalculatorFormPresent();
            Assert.assertTrue(calcFormPresent, "Calculator form not present");
        }

        @Test(priority = 2,dependsOnMethods = "isCalculatorFormPresent", dataProvider = "resultPageCheck",
        dataProviderClass = utils.MainDataProvider.class)
        public void puttingCalculatorFieldsAndNavigatingToResultPage(String age, String pulse, String bp) {
            logger.info("TC008_ResultPageValidationTest - Starting test: puttingCalculatorFieldsAndNavigatingToResultPage");

            // Enter
            calculationForm.enterAge(age);
            calculationForm.enterPulse(pulse);
            calculationForm.enterBloodPressure(bp);

            // Action
            calculationForm.clickCalculate();

            // (Optional) small wait to avoid timing issues
            String expectedUrl = "https://hackvyatharth.github.io/Vitalguard_Team_Vanguardians/result.html";
            try {
                new WebDriverWait(driver, Duration.ofSeconds(3))
                        .until(ExpectedConditions.or(
                                ExpectedConditions.alertIsPresent(),
                                ExpectedConditions.urlToBe(expectedUrl)
                        ));
            } catch (Exception ignored) {}

            // Verify
            String currUrl = driver.getCurrentUrl();
            Assert.assertTrue(expectedUrl.equals(currUrl),
                    "Should be redirected to result page. Actual: " + currUrl);
        }

        @Test(priority = 3,
                dependsOnMethods = "puttingCalculatorFieldsAndNavigatingToResultPage")
        public void resultPageUICheck() {
            logger.info("TC008_ResultPageValidationTest - Starting test: resultPageUICheck");
            Assert.assertTrue(topNavigation.isImagePresent(),         "Logo should be visible");
            Assert.assertTrue(topNavigation.isVitalGuardTextLinkPresent(),     "Logo text should be visible");
            Assert.assertTrue(resultPage.isResultBoxPresent(),   "Result box should be visible");
            Assert.assertTrue(resultPage.isHeadingPresent(),     "Heading should be visible");
            Assert.assertTrue(resultPage.isResultPresent(),    "Result should be displayed");
            Assert.assertTrue(resultPage.isFeedbackBoxPresent(), "Feedback box must be present");
        }

        @Test(priority = 4,dependsOnMethods = "resultPageUICheck")
        void isScrollable() {
            logger.info("TC008_ResultPageValidationTest - Starting test: isScrollable");

            SoftAssert sa = new SoftAssert();
            WebElement textArea = driver.findElement(By.id("feedback"));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            long scrollHeight = ((Number) js.executeScript("return arguments[0].scrollHeight;", textArea)).longValue();
            long clientHeight = ((Number) js.executeScript("return arguments[0].clientHeight;", textArea)).longValue();

            sa.assertTrue(scrollHeight > clientHeight, "Result textbox should be scrollable");
            sa.assertAll();
        }

        @Test(priority = 5,dependsOnMethods = "isScrollable")
        void isResizable() {
            logger.info("TC008_ResultPageValidationTest - Starting test: isResizable");

            SoftAssert sa = new SoftAssert();
            WebElement textArea = driver.findElement(By.id("feedback"));
            String resizeCSS = textArea.getCssValue("resize");

            sa.assertTrue(resizeCSS != null && !resizeCSS.equalsIgnoreCase("none"),
                    "Result textbox should be resizable");
            sa.assertAll();
        }

        @Test(priority = 6,dependsOnMethods = "isResizable")
        public void goToHomeViaLogoText() {
            logger.info("TC008_ResultPageValidationTest- Starting test: goToHomeViaLogoText");
            topNavigation.goToVitalGuardHomePage();

            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("index.html"),
                    "Expected 'index.html' in URL. Actual: " + currentUrl);
        }
}
