package testBase;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.IExecutionListener;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import static org.openqa.selenium.Platform.WIN11;

public class BaseTest {
    public static WebDriver driver;
    public Properties properties;
    public Logger logger;

    @Parameters({"browser", "operatingSystem"})
    @BeforeClass(alwaysRun = true)
    public void setup(@Optional("chrome") String br,@Optional("windows") String os) throws IOException {
        //setting up config properties
        FileReader fileReader=new FileReader(System.getProperty("user.dir")+"//src//test//resources//config.properties");
        properties=new Properties();
        properties.load(fileReader);
        //setting up logger file
        logger= LogManager.getLogger(this.getClass());
        String hubURl="http://localhost:4444/wd/hub";


        if(properties.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
            DesiredCapabilities capabilities=new DesiredCapabilities();
            //os
            if(os.equalsIgnoreCase("Windows"))
            {
                capabilities.setPlatform(Platform.WIN11);
            }
            else if (os.equalsIgnoreCase("mac")) {
                capabilities.setPlatform(Platform.MAC);
            }
            else
            {
                System.out.println("No matching OS");
                return;
            }
            //browser
            switch (br.toLowerCase())
            {
                case "chrome":
                   capabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    capabilities.setBrowserName("MicrosoftEdge");
                    break;
                default:
                    System.out.println("Invalid browser name");
                    return;

            }
            driver=new RemoteWebDriver(new URL(hubURl),capabilities);

        }
        if(properties.getProperty("execution_env").equalsIgnoreCase("local"))
        {

            switch (br.toLowerCase())
            {
                case "chrome":
                    driver=new ChromeDriver();
                    break;
                case "edge":
                    driver=new EdgeDriver();
                    break;
                default:
                    System.out.println("Invalid browser name");
                    return;
            }

        }
        driver.get(properties.getProperty("url"));
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

    }
    @AfterClass(alwaysRun = true)
    public void teardown() {
        // Teardown code here
        driver.quit();
    }
    public String captureScreen(String tname)throws IOException
    {
        String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
        File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timeStamp+".png";
        File targetFile=new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }

}
