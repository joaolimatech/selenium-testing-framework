package com.demoqa.pages.widgets;

import org.openqa.selenium.By;
import util.DropDownUtility;

public class DatePickerMenuPage extends WidgetPage{
    private By dateField = By.id("datePickerMonthYearInput");
    private By yearDropDown = By.cssSelector(".react-datepicker__year-select");
    private By monthDropDown = By.className("react-datepicker__month-select"); // We can use cssSelector with the . because it is a class OR className, the class name

    //privado pois a classe de teste não deve ter acesso a API WebDriver diretamente
    private By getDayValue(String day){
        return By.xpath("//div[contains(@class,'react-datepicker__day react-datepicker__day--')][text()='"+day.trim()+"']");
    }

    public void clickDay(String day){
        click(getDayValue(day));
    }

    public boolean isDayInMonth(String day){
        return find(getDayValue(day)).isDisplayed();
    }

    public void clickSelectDate(){
        click(dateField);
    }

    public String getDate(){
        return find(dateField).getAttribute("value"); // The input tag has an attribute called value that contains the date value.
    }

    public void selectMonth(String month){
        DropDownUtility.selectByVisibleText(monthDropDown, month);
    }

    public void selectYear(String year){
        DropDownUtility.selectByVisibleText(yearDropDown, year);
    }
}
