package com.demoqa.pages.widgets;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;
import util.JavascriptUtility;

public class WidgetPage extends HomePage {
    private By selectMenuButton = By.xpath("//li[@id='item-8']//span[text()='Select Menu']");
    private By datePickerMenuItem = By.xpath("//li[@id='item-2']//span[text()='Date Picker']");

    public SelectMenuPage clickeSelectMenuButton(){
        JavascriptUtility.scrollToElementJS(selectMenuButton);
        click(selectMenuButton);
        return new SelectMenuPage();
    }

    public DatePickerMenuPage clickDatePickerMenuButton(){
        JavascriptUtility.scrollToElementJS(datePickerMenuItem);
        click(datePickerMenuItem);
        return new DatePickerMenuPage();
    }

}
