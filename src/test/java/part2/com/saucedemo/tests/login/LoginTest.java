package part2.com.saucedemo.tests.login;

import com.saucedemo.pages.ProductPage;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

@Slf4j
public class LoginTest extends BaseTest {
    @Test
    public void testLoginErrorMessage(){
        loginPage.setUserFiedl("standard_user");
        loginPage.setPassField("xyz30");
        loginPage.clickButton();
        String message = loginPage.getErrorMessage();
        log.info("Error message: {}", message);
        Assert.assertTrue(message.contains("Epic sadface"));
    }
}












