package com.demoqa.pages.elements;

import com.demoqa.pages.HomePage;
import org.openqa.selenium.By;

public class ElementsPage extends HomePage {
    private By webTablesMenuItem = By.xpath("/html/body/div/div/div/div/div[1]/div/div/div[1]/div/ul/li[4]/a/span"); //li[@id='item-3']//span[text()='Web Tables']
    private By linkMenuItem = By.xpath("//li[@id='item-5']//span[text()='Links']");

    public WebTablesPage clickWebTables(){
        click(this.webTablesMenuItem);
        return new WebTablesPage();
    }

    public LinkPage clickLinkPage(){
        click(linkMenuItem);
        return new LinkPage();
    }

}
