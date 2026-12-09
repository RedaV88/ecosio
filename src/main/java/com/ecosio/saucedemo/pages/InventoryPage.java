package com.ecosio.saucedemo.pages;

import com.ecosio.saucedemo.model.ProductSort;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Supplier;

import static org.openqa.selenium.support.ui.ExpectedConditions.refreshed;

public final class InventoryPage extends BasePage {

    @FindBy(id = "inventory_container")
    private WebElement inventory;

    @FindBy(xpath = "//select[@data-test='product-sort-container']")
    private WebElement sort;

    private final ProductList products;
    private final SiteHeader header = new SiteHeader();

    public InventoryPage() {
        initElements();
        products = new ProductList(inventory);
    }

    public InventoryPage waitUntilReady() {
        waitForHeading("Products");
        return this;
    }

    public String title() {
        return heading();
    }

    public List<String> productNames() {
        return readTexts(products::itemNames);
    }

    public List<BigDecimal> prices() {
        return readTexts(products::itemPrices).stream()
                .map(price -> new BigDecimal(price.replace("$", "")))
                .toList();
    }

    public InventoryPage sortBy(ProductSort sortOption) {
        Select dropdown = new Select(visible(sort));
        if (sortOption.value().equals(dropdown.getFirstSelectedOption().getDomProperty("value"))) {
            return this;
        }
        List<String> before = productNames();
        dropdown.selectByValue(sortOption.value());
        wait.until(refreshed(driver -> {
            List<String> names = products.itemNames();
            return names.size() == before.size() && !names.contains("") && !names.equals(before);
        }));
        return this;
    }

    public InventoryPage addToCart(String productName) {
        int before = header.cartCount();
        click(products.clickableAction(productName));
        wait.until(refreshed(driver -> header.cartCount() == before + 1));
        return this;
    }

    public int cartCount() {
        return header.cartCount();
    }

    public CartPage openCart() {
        return header.openCart();
    }

    public LoginPage logout() {
        return header.logout();
    }

    private List<String> readTexts(Supplier<List<String>> read) {
        return wait.until(refreshed(driver -> {
            List<String> values = read.get();
            return values.isEmpty() || values.contains("") ? null : values;
        }));
    }
}
