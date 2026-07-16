package part3_4.com.demoqa.base.tests.part3.javascript;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class JavascriptTest extends BaseTest {

    @Test(enabled = false)
    public void testScrollingToElement(){
        homePage.goToForms();
    }

}
