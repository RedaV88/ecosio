package com.ecosio.saucedemo;

import com.ecosio.saucedemo.model.Products;
import com.ecosio.saucedemo.model.User;
import com.ecosio.saucedemo.pages.CartPage;
import com.ecosio.saucedemo.pages.InventoryPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Tag("e2e")
@DisplayName("Cart")
public final class CartTest extends BaseTest {

    @Test
    @DisplayName("An added product appears in the cart and can be removed")
    void addedProductCanBeRemoved() {
        String productToAdd = Products.BACKPACK;
        String expectedBackpackPrice = "$29.99";
        int expectedCartCountAfterAdding = 1;

        InventoryPage catalog = loginAs(User.standard());
        assertSoftly(softly ->
                softly.assertThat(catalog.cartCount())
                        .as("cart starts empty")
                        .isZero());

        catalog.addToCart(productToAdd);
        CartPage cart = catalog.openCart();

        assertSoftly(softly -> {
            softly.assertThat(cart.itemNames())
                    .as("cart item")
                    .containsExactly(productToAdd);
            softly.assertThat(cart.itemPrices())
                    .as("cart price")
                    .containsExactly(expectedBackpackPrice);
            softly.assertThat(cart.cartCount())
                    .as("cart badge")
                    .isEqualTo(expectedCartCountAfterAdding);
        });

        cart.remove(productToAdd);

        assertSoftly(softly -> {
            softly.assertThat(cart.itemNames())
                    .as("cart after removal")
                    .isEmpty();
            softly.assertThat(cart.cartCount())
                    .as("cart badge after removal")
                    .isZero();
        });
    }
}
