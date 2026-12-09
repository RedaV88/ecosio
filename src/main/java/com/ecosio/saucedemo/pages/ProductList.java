package com.ecosio.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

final class ProductList {

    @FindBy(xpath = ".//*[@data-test='inventory-item']")
    private List<WebElement> rows;

    @FindBy(xpath = ".//*[@data-test='inventory-item-name']")
    private List<WebElement> nameElements;

    @FindBy(xpath = ".//*[@data-test='inventory-item-price']")
    private List<WebElement> priceElements;

    ProductList(WebElement root) {
        PageFactory.initElements(new DefaultElementLocatorFactory(root), this);
    }

    ExpectedCondition<WebElement> clickableAction(String productName) {
        return driver -> {
            InventoryCard card = findByName(productName);
            return card == null ? null : elementToBeClickable(card.action()).apply(driver);
        };
    }

    InventoryCard findByName(String productName) {
        for (WebElement row : rows) {
            InventoryCard card = new InventoryCard(row);
            if (productName.equals(card.name())) {
                return card;
            }
        }
        return null;
    }

    List<String> itemNames() {
        return texts(nameElements);
    }

    List<String> itemPrices() {
        return texts(priceElements);
    }

    private List<String> texts(List<WebElement> elements) {
        return elements.stream()
                .map(element -> element.getText().trim())
                .toList();
    }
}
