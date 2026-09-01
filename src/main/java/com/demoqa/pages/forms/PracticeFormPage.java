package com.demoqa.pages.forms;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import util.JavascriptUtility;

@Getter
public class PracticeFormPage extends FormsPage {
    private By femaleRadioButton = By.id("gender-radio-2");
    private By sportsCheckBoxButton = By.id("hobbies-checkbox-1");
    private By readingCheckBoxButton = By.id("hobbies-checkbox-2");
    private By musicCheckBoxButton = By.id("hobbies-checkbox-3");
    private By submitButton = By.id("submit");

    public void clickFemaleRadioButton() {
        JavascriptUtility.scrollToElementJS(this.femaleRadioButton);
//        click(femaleRadioButton);//  driver.findElement(femaleRadioButton).click();
        /*
         * If the method click that uses just findElementy(By locator).click() doesnt work for radio Buttons,
         * we should use the Javascript click
         * */
        JavascriptUtility.clickJS(this.femaleRadioButton);
    }

    public boolean isFemaleRadioButtonSelected() {
        return find(femaleRadioButton).isSelected();
    }

    public void clickSportCheckBox() {
        boolean isButtonSelected = find(sportsCheckBoxButton).isSelected();
        if (!isButtonSelected) {
            JavascriptUtility.scrollToElementJS(sportsCheckBoxButton);
            JavascriptUtility.clickJS(sportsCheckBoxButton);
        }
    }

    public void clickReadingCheckBox() {
        boolean isButtonSelected = find(readingCheckBoxButton).isSelected();
        if (!isButtonSelected) {
            JavascriptUtility.scrollToElementJS(readingCheckBoxButton);
            JavascriptUtility.clickJS(readingCheckBoxButton);
        }
    }

    public void clickMusicCheckBox() {
        boolean isButtonSelected = find(musicCheckBoxButton).isSelected();
        if (!isButtonSelected) {
            JavascriptUtility.scrollToElementJS(musicCheckBoxButton);
            JavascriptUtility.clickJS(musicCheckBoxButton);
        }
    }

    public void clickCheckBox(By locator) {
        boolean isButtonSelected = find(locator).isSelected();
        if (!isButtonSelected) {
            JavascriptUtility.scrollToElementJS(locator);
            JavascriptUtility.clickJS(locator);
        }
    }

    public void unclickReadingCheckBox() {
        boolean isButtonSelected = find(readingCheckBoxButton).isSelected();
        if (isButtonSelected) {
            JavascriptUtility.scrollToElementJS(readingCheckBoxButton);
            JavascriptUtility.clickJS(readingCheckBoxButton);
        }
    }

    public boolean isReadingSelected(){
        return find(this.readingCheckBoxButton).isSelected();
    }

    public void clickSubmitButton(){
        JavascriptUtility.scrollToElementJS(submitButton);
        click(submitButton);
    }
}
