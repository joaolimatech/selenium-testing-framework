package part3_4.com.demoqa.base.tests.part3.forms;

import com.demoqa.pages.forms.PracticeFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class RadioButtonTest extends BaseTest {


    @Test
    public void testRadioButton(){
        PracticeFormPage practiceFormPage =  homePage.goToForms().clickPracticeForm();
        practiceFormPage.clickFemaleRadioButton();
        boolean femaleButtonSeleccted = practiceFormPage.isFemaleRadioButtonSelected();
        Assert.assertTrue(femaleButtonSeleccted, "\nFemale radio button not selected");
    }

}
