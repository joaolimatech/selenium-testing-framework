package com.demoqa.pages.widgets;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;
import util.JavascriptUtility;

public class WidgetPage extends HomePage {
    private By selectMenuButton = By.xpath("//li[@id='item-8']//span[text()='Select Menu']");

    public SelectMenuPage clickeSelectMenuButton(){
        JavascriptUtility.scrollToElementJS(selectMenuButton);
        click(selectMenuButton);
        return new SelectMenuPage();
    }

}
