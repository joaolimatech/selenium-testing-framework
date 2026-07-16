package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginShouldFail {
    //Control the browser and help find elements
    WebDriver driver;

    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    /*Like a finally, helps to finish propperly the test*/
    @AfterClass
    public void tearDown(){
//        driver.close(); //Close just the opened tab
//        driver.quit(); //quit every tab, including shutting down the driver
    }

    @Test
    public void testLoggingIntoApplication() throws InterruptedException {
        Thread.sleep(2000); //Not recommended, just for demonstration
        WebElement usernameElement =  driver.findElement(By.name("username")); //Right click, inspect and get the name
        usernameElement.sendKeys("Admin");

        WebElement passElement = driver.findElement(By.name("password"));
        passElement.sendKeys("admin123");

        driver.findElement(By.tagName("button")).click();
        Thread.sleep(2000);

        String titleName = driver.findElement(By.tagName("h6")).getText();
        System.out.println(titleName);
        Assert.assertNotEquals(titleName, "Dashboard");
    }
}
