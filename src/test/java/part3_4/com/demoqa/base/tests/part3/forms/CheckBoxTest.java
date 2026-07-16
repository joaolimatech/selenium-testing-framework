package part3_4.com.demoqa.base.tests.part3.forms;

import com.base.BasePage;
import com.demoqa.pages.HomePage;
import com.demoqa.pages.forms.FormsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class CheckBoxTest extends BaseTest {

    @Test
    public void testCheckbox(){
        var formsPage = homePage.goToForms().clickPracticeForm();
        /*formsPage.clickSportCheckBox();
        formsPage.clickReadingCheckBox();
        formsPage.clickMusicCheckBox();
        */
        formsPage.clickCheckBox(formsPage.getSportsCheckBoxButton());
        formsPage.clickCheckBox(formsPage.getReadingCheckBoxButton());
        formsPage.clickCheckBox(formsPage.getMusicCheckBoxButton());
        formsPage.unclickReadingCheckBox();

        boolean isReadingChecked = formsPage.isReadingSelected();
        Assert.assertFalse(isReadingChecked, "reading checkbox is selected \n\n");

    }

}
