package com.demoqa.pages.elements;

import org.openqa.selenium.By;

public class WebTablesPage extends  ElementsPage {

    private By registrationAgeField = By.id("age");
    private By submitButton = By.id("submit");

    public void clickEdit(String whereEmail){
        String xPtah = String.format("//td[text()='%s']//following::span[@title='Edit']", whereEmail.trim());
        By editIcon = By.xpath(xPtah);
        click(editIcon);
    }

    public void setAge(String age){
        set(registrationAgeField, age);
    }

    public void submitButton(){
        click(this.submitButton);
    }

    public String getTableAge(String whereEmail){
        By tableAge = By.xpath("//td[text()='"+whereEmail+"']//preceding::td[1]");
        return find(tableAge).getText();
    }

}
