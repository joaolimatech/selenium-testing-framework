package part3_4.com.demoqa.base.tests.part3.elements;

import com.base.BasePage;
import com.demoqa.pages.elements.WebTablesPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class WebTableTest extends BaseTest {

    @Test
    public void testWebTable(){
        String email = "kierra@example.com";
        WebTablesPage webTablesPage = homePage.goToElements().clickWebTables();
        webTablesPage.clickEdit(email);
        webTablesPage.setAge("34");
        webTablesPage.submitButton();
        String actualAge = webTablesPage.getTableAge(email);
        String exptecedAge = "34";
        Assert.assertEquals(actualAge, exptecedAge, "\nActual and expected ages do not match");
    }
}
