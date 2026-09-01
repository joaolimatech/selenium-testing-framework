package part3_4.com.demoqa.base;

import com.demoqa.pages.HomePage;
import com.base.BasePage;
import lombok.Getter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import util.Utility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
public class BaseTest {
    private WebDriver webDriver;
    protected BasePage basePage;
    protected HomePage homePage;
    private String DEMOQA_URL = "https://demoqa.com/";

    @BeforeClass
    public void setUp(){
        webDriver = new FirefoxDriver();
        webDriver.manage().window().maximize();

    }

    //Execute before each method with @Test
    @BeforeMethod
    public void loadApplication()  {
        webDriver.get(DEMOQA_URL);
        basePage = new BasePage();
        basePage.setDriver(webDriver);
        Utility.setUtilityDriver();
        homePage = new HomePage();
    }

    @AfterMethod
    public void takeFailedResultScreenshot(ITestResult testResult){
        if(ITestResult.FAILURE == testResult.getStatus()){
            TakesScreenshot screenshot= (TakesScreenshot) webDriver;
           File source= screenshot.getScreenshotAs(OutputType.FILE);

           LocalDateTime now =   LocalDateTime.now();
            String dataFormat = now.format(DateTimeFormatter.ofPattern("dd-MM-yy_HH-mm-ss"));

           File destination = new File(System.getProperty("user.dir") + "/resources/screenshots/" + testResult.getName()
            +dataFormat +".png"
                   );

            try {
                FileHandler.copy(source, destination);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Screenshot located at "+destination.getAbsolutePath());

        }

    }

    @AfterClass
    public void tearDown(){
        BasePage.delay(5);
        webDriver.quit();
    }


}
