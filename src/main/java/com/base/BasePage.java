package com.base;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Superclass. It won't be abstract because we will instantiate it.
@Slf4j
public  class BasePage {

    public static WebDriver driver;

    public void setDriver(WebDriver driver){
        BasePage.driver = driver;
    }

    protected WebElement find(By locator){
        return  driver.findElement(locator);
    }

    protected void set(By locator, String text){
        find(locator).clear(); // Clear the input if it already has a value
        find(locator).sendKeys(text);
    }

    protected void click(By locator){
        find(locator).click(); //Click button, link, whateaver
    }

    //Demonstration only, we should not use thread sleep in real projects.
    public  static void delay(int seconds){
        seconds = seconds*1000;
        try {
            Thread.sleep(seconds);
        } catch (Exception e){
            log.error("Error while executing thread.sleep {}",e.getMessage());
//            e.printStackTrace();
        }
    }
}
