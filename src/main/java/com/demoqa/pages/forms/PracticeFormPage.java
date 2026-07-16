package com.demoqa.pages.forms;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import util.JavascriptUtility;

public class PracticeFormPage extends FormsPage {
    private By femaleRadioButton = By.id("gender-radio-2");

    public void clickFemaleRadioButton(){
        JavascriptUtility.scrollToElementJS(this.femaleRadioButton);
//        click(femaleRadioButton);//  driver.findElement(femaleRadioButton).click();
        /*
        * If the method click that uses just findElementy(By locator).click() doesnt work for radio Buttons,
        * we should use the Javascript click
        * */
        JavascriptUtility.clickJS(this.femaleRadioButton);
    }
}
