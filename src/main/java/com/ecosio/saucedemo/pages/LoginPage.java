package com.ecosio.saucedemo.pages;

import com.ecosio.config.Configuration;
import com.ecosio.saucedemo.model.User;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public final class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement error;

    public LoginPage() {
        initElements();
    }

    public LoginPage open() {
        driver.get(Configuration.baseUrl());
        return waitUntilReady();
    }

    public LoginPage waitUntilReady() {
        visible(loginButton);
        return this;
    }

    public InventoryPage login(User user) {
        submit(user);
        return new InventoryPage().waitUntilReady();
    }

    public LoginPage submit(User user) {
        type(username, user.username());
        type(password, user.password());
        click(loginButton);
        return this;
    }

    public String errorMessage() {
        return text(error);
    }

    public boolean showsLoginForm() {
        try {
            return loginButton.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException ex) {
            return false;
        }
    }

    public String url() {
        return driver.getCurrentUrl();
    }
}
