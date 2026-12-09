package com.ecosio.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public final class CheckoutOverviewPage extends BasePage {

    @FindBy(css = "[data-test='cart-list']")
    private WebElement cartListElement;

    @FindBy(xpath = "//div[@data-test='payment-info-value']")
    private WebElement payment;

    @FindBy(xpath = "//div[@data-test='shipping-info-value']")
    private WebElement shipping;

    @FindBy(xpath = "//div[@data-test='subtotal-label']")
    private WebElement itemTotal;

    @FindBy(xpath = "//div[@data-test='tax-label']")
    private WebElement tax;

    @FindBy(xpath = "//div[@data-test='total-label']")
    private WebElement total;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutOverviewPage() {
        initElements();
    }

    public CheckoutOverviewPage waitUntilReady() {
        waitForHeading("Checkout: Overview");
        return this;
    }

    public List<String> itemNames() {
        return new ProductList(visible(cartListElement)).itemNames();
    }

    public String payment() {
        return text(payment);
    }

    public String shipping() {
        return text(shipping);
    }

    public String itemTotal() {
        return text(itemTotal);
    }

    public String tax() {
        return text(tax);
    }

    public String total() {
        return text(total);
    }

    public CheckoutCompletePage finish() {
        click(finishButton);
        return new CheckoutCompletePage().waitUntilReady();
    }
}
