package com.ecosio.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.refreshed;

public final class CartPage extends BasePage {

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(css = "[data-test='cart-list']")
    private WebElement cartListElement;

    private final ProductList products;
    private final SiteHeader header = new SiteHeader();

    public CartPage() {
        initElements();
        products = new ProductList(cartListElement);
    }

    public CartPage waitUntilReady() {
        waitForHeading("Your Cart");
        return this;
    }

    public List<String> itemNames() {
        return products.itemNames();
    }

    public List<String> itemPrices() {
        return products.itemPrices();
    }

    public CartPage remove(String productName) {
        int before = header.cartCount();
        click(products.clickableAction(productName));
        wait.until(refreshed(driver ->
                header.cartCount() == before - 1 && products.findByName(productName) == null));
        return this;
    }

    public int cartCount() {
        return header.cartCount();
    }

    public CheckoutInformationPage checkout() {
        click(checkoutButton);
        return new CheckoutInformationPage().waitUntilReady();
    }

}
