package com.demoqa.pages;

import com.demoqa.pages.forms.FormsPage;
import com.base.BasePage;
import org.openqa.selenium.By;
import util.JavascriptUtility;

public class HomePage extends BasePage {
    private By formCard = By.xpath("//div[@id='root']//h5[text()='Forms']");

    public FormsPage goToForms(){
        JavascriptUtility.scrollToElementJS(formCard);
        click(formCard);
        return new FormsPage();
    }

}
