package com.ecosio.saucedemo.pages;

import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

final class SiteHeader extends BasePage {

    @FindBy(xpath = "//a[@data-test='shopping-cart-link']")
    private WebElement cartLink;

    @FindBy(xpath = "//span[@data-test='shopping-cart-badge']")
    private List<WebElement> cartBadges;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    SiteHeader() {
        initElements();
    }

    int cartCount() {
        String value = cartBadges.stream().findFirst().map(WebElement::getText).orElse("").trim();
        return value.isEmpty() ? 0 : Integer.parseInt(value);
    }

    CartPage openCart() {
        click(cartLink);
        return new CartPage().waitUntilReady();
    }

    LoginPage logout() {
        click(menu);
        // The menu slides in. Wait until the link is actually on screen before clicking it.
        click(driver -> {
            Rectangle bounds = logoutLink.getRect();
            return bounds.getX() >= 0 && bounds.getWidth() > 0
                    ? elementToBeClickable(logoutLink).apply(driver) : null;
        });
        return new LoginPage().waitUntilReady();
    }
}
