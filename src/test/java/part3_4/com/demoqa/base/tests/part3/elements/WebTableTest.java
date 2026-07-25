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
        String newEmail = "kierra.gentry@gmail.com";
        WebTablesPage webTablesPage = homePage.goToElements().clickWebTables();
        webTablesPage.clickEdit(email);
        webTablesPage.setAge("34");
        webTablesPage.setEmail(newEmail);
        webTablesPage.submitButton();
        String actualEmail = webTablesPage.getEmail(newEmail);
        Assert.assertEquals(actualEmail, newEmail, "Actual email is not "+newEmail);
        String actualAge = webTablesPage.getTableAge(newEmail);
        String exptecedAge = "34";

        Assert.assertEquals(actualAge, exptecedAge, "\nActual and expected ages do not match");
    }
}
