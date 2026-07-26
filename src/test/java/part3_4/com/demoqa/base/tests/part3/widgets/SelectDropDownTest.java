package part3_4.com.demoqa.base.tests.part3.widgets;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import java.util.Arrays;
import java.util.List;

public class SelectDropDownTest extends BaseTest {

    @Test
    public void testMultiSelectDropDown(){
        var selectMenuPage = homePage.goToWidget().clickeSelectMenuButton();
        selectMenuPage.selectStandartMulti("Volvo");
        selectMenuPage.selectStandartMulti(1);
        selectMenuPage.selectStandartMulti("Audi");
        selectMenuPage.selectStandartMulti(2);

        selectMenuPage.deselectStandardtMulti("saab");
        List<String> actualSelectedOptinos = selectMenuPage.getAllSelectedStandartMultiOptions();
        List<String> dropDownVisibleTextOptions = Arrays.asList("Volvo","Opel","Saab","Audi");
        for (String d : dropDownVisibleTextOptions) {
            if(!d.equalsIgnoreCase("Saab"))
                Assert.assertTrue(actualSelectedOptinos.contains(d), d+" is not selected\n");
            else
                Assert.assertFalse(actualSelectedOptinos.contains(d), d+" is not selected\n");
        }

        /*Assert.assertTrue(actualSelectedOptinos.contains("Volvo"), "Volvo is not selected");
        Assert.assertTrue(actualSelectedOptinos.contains("Opel"), "Opel is not selected");
        Assert.assertTrue(actualSelectedOptinos.contains("Saab"), "Saab is not selected");
        Assert.assertTrue(actualSelectedOptinos.contains("Audi"), "Audi is not selected");*/
    }
}
