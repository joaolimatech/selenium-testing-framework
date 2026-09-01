package part3_4.com.demoqa.base.tests.part4.screenshot;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class CaptureFailedScreenshotTest extends BaseTest {

    @Test
    public void testClickingSubmitButtonWithouJavascriptExecutor(){
        var practiceForm = homePage.goToForms().goToPracticeForm();
        practiceForm.clickSubmitButton();
    }

}
