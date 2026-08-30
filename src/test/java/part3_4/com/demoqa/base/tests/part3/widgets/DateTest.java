package part3_4.com.demoqa.base.tests.part3.widgets;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class DateTest extends BaseTest {

    @Test
    public void testSelectingDate(){
        String month= "December";
        String year = "2004";
        String day="25";
        String monthNumber = "12";

        var datePickerPage = homePage.goToWidget().clickDatePickerMenuButton();
        datePickerPage.clickSelectDate();
        datePickerPage.selectMonth(month);
        datePickerPage.selectYear(year);
        if(datePickerPage.isDayInMonth(day)){
            datePickerPage.clickDay(day);
        } else
            System.out.printf("A dia %s não está no calendário\n.",day);

        String actualDate = datePickerPage.getDate();
        String expectedDate = monthNumber+ "/"+day+"/"+year;
        Assert.assertEquals(actualDate, expectedDate,
                "\nAcutal and expected date do not match. Actual("+actualDate+"), expected("+expectedDate+")");

    }

}
