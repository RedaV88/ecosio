package com.ecosio.saucedemo.pages;

import com.ecosio.saucedemo.model.CheckoutInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public final class CheckoutInformationPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement error;

    public CheckoutInformationPage() {
        initElements();
    }

    public CheckoutInformationPage waitUntilReady() {
        waitForHeading("Checkout: Your Information");
        return this;
    }

    public CheckoutOverviewPage continueWith(CheckoutInformation information) {
        type(firstName, information.firstName());
        type(lastName, information.lastName());
        type(postalCode, information.postalCode());
        click(continueButton);
        return new CheckoutOverviewPage().waitUntilReady();
    }

    public CheckoutInformationPage continueWithoutInformation() {
        click(continueButton);
        return this;
    }

    public String errorMessage() {
        return text(error);
    }
}
