package com.ecosio.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

final class InventoryCard {

    @FindBy(xpath = ".//div[@data-test='inventory-item-name']")
    private WebElement name;

    @FindBy(xpath = ".//div[@data-test='inventory-item-price']")
    private WebElement price;

    @FindBy(xpath = ".//button[starts-with(@id,'add-to-cart') or starts-with(@id,'remove')]")
    private WebElement action;

    InventoryCard(WebElement root) {
        PageFactory.initElements(new DefaultElementLocatorFactory(root), this);
    }

    String name() {
        return name.getText().trim();
    }

    WebElement action() {
        return action;
    }
}
