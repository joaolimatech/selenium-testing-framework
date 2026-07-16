package part2.com.saucedemo.tests.products;

import com.saucedemo.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

public class ProductTest extends BaseTest {

    @Test
    public void testProductHeaderIsDisplayed(){
        ProductPage productPage = loginPage.logIntoApplication("standard_user", "secret_sauce");
        Assert.assertTrue(productPage.isProductHeaderDisplayed(), "\n Product header is not displayed.");
    }
}









