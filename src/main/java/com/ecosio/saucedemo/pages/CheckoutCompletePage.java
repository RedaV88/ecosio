package com.ecosio.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public final class CheckoutCompletePage extends BasePage {

    @FindBy(xpath = "//h2[@data-test='complete-header']")
    private WebElement completeHeading;

    @FindBy(xpath = "//div[@data-test='complete-text']")
    private WebElement completeMessage;

    public CheckoutCompletePage() {
        initElements();
    }

    public CheckoutCompletePage waitUntilReady() {
        waitForHeading("Checkout: Complete!");
        return this;
    }

    @Override
    public String heading() {
        return text(completeHeading);
    }

    public String message() {
        return text(completeMessage);
    }
}
