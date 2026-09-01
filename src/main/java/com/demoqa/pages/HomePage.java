package com.demoqa.pages;

import com.demoqa.pages.elements.ElementsPage;
import com.demoqa.pages.forms.FormsPage;
import com.base.BasePage;
import com.demoqa.pages.alerts.AlertsPage;
import com.demoqa.pages.widgets.WidgetPage;
import org.openqa.selenium.By;
import util.JavascriptUtility;

public class HomePage extends BasePage {
    private By formCard = By.xpath("//div[@id='root']//h5[text()='Forms']");
    private By elementsCard = By.xpath("//div[@id='root']//h5[text()='Elements']");
    private By widgetsCard = By.xpath("//div[@id='root']//h5[text()='Widgets']");
    private By alertsCard = By.xpath("//div[@id='root']//h5[contains(text(),'Alerts')]");


    public FormsPage goToForms(){
        JavascriptUtility.scrollToElementJS(formCard);
        click(formCard);
        return new FormsPage();
    }

    public ElementsPage goToElements(){
        JavascriptUtility.scrollToElementJS(elementsCard);
        click(elementsCard);
        return new ElementsPage();
    }

    public WidgetPage goToWidget(){
        JavascriptUtility.scrollToElementJS(widgetsCard);
        click(widgetsCard);
        return new WidgetPage();
    }

    public AlertsPage goToAlertsPage(){
        JavascriptUtility.scrollToElementJS(alertsCard);
        click(alertsCard);
        return new AlertsPage();
    }

}
