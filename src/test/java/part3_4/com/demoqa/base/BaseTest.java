package part3_4.com.demoqa.base;

import com.demoqa.pages.HomePage;
import com.base.BasePage;
import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import util.Utility;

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

    @AfterClass
    public void tearDown(){
        BasePage.delay(5);
        webDriver.quit();
    }


}
