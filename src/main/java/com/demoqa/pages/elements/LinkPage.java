package com.demoqa.pages.elements;

import org.openqa.selenium.By;
import util.JavascriptUtility;

public class LinkPage extends ElementsPage{
     By badRequestLink = By.id("bad-request");
    By forbiddenLink = By.id("forbidden");
    By responseLink = By.id("linkResponse");

    public void clickLink(String linkText){
        By link ;
        switch (linkText) {
            case "bad-request":
                link= badRequestLink;
                break;

            case "forbidden":
                link =forbiddenLink;
                break;

            default:
                link = badRequestLink; //Just to avoid it being null
        }

        JavascriptUtility.scrollToElementJS(link);
        click(link);
    }

    public String getResponseLink (){
        delay(1);
        return find(responseLink).getText();
    }
}
