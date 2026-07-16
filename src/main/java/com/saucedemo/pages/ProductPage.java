package com.saucedemo.pages;

import com.base.BasePage;
import org.openqa.selenium.By;

public class ProductPage extends BasePage {
    private By productHeader = By.xpath("//span[text()='Products']");

    public boolean isProductHeaderDisplayed(){
        return find(this.productHeader).isDisplayed(); // Returns true if the element is visible to the user.
    }
}
