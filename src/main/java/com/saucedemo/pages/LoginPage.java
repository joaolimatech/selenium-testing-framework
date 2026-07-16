package com.saucedemo.pages;

import com.base.BasePage;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

@Slf4j
public class LoginPage extends BasePage {
    private By userFiedl = By.id("user-name");
    private By passField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("#login_button_container h3");

    public void setUserFiedl(String userName) {
        set(this.userFiedl, userName);
    }

    public void setPassField(String pass) {
        set(this.passField, pass);
    }

    // Clicking the login button navigates to the Products page,
// so return a ProductPage object.
    public ProductPage clickButton() {
        click(this.loginButton);
        return new ProductPage();
    }

    // Convenience method that enters the username and password, clicks the login button, and returns the Products page.
    public ProductPage logIntoApplication(String username, String pass) {
        setUserFiedl(username);
        setPassField(pass);
        return clickButton();
    }

    public String getErrorMessage(){
        String messageError =find(this.errorMessage).getText();
        log.info("There was an error while trying to log in: {}", messageError);
        return messageError;
    }

}
