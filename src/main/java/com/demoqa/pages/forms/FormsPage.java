package com.demoqa.pages.forms;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;
import util.JavascriptUtility;

public class FormsPage extends HomePage {
    private By practiceForm = By.xpath("//li[@id='item-0']//span[text()='Practice Form']");

    public PracticeFormPage clickPracticeForm(){
        JavascriptUtility.scrollToElementJS(this.practiceForm);
        click(this.practiceForm);
        return new PracticeFormPage();
    }
}
