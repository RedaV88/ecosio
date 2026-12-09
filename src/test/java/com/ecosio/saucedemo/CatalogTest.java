package com.ecosio.saucedemo;

import com.ecosio.saucedemo.model.ProductSort;
import com.ecosio.saucedemo.model.Products;
import com.ecosio.saucedemo.model.User;
import com.ecosio.saucedemo.pages.InventoryPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Tag("e2e")
@DisplayName("Catalog")
public final class CatalogTest extends BaseTest {

    @Test
    @DisplayName("Products can be sorted by price, low to high")
    void productsSortByPriceLowToHigh() {
        int expectedProductCount = 6;
        String expectedCheapestProduct = Products.ONESIE;
        String expectedMostExpensiveProduct = Products.FLEECE_JACKET;
        BigDecimal expectedLowestPrice = new BigDecimal("7.99");
        BigDecimal expectedHighestPrice = new BigDecimal("49.99");

        InventoryPage catalog = loginAs(User.standard()).sortBy(ProductSort.PRICE_LOW_TO_HIGH);

        List<String> names = catalog.productNames();
        List<BigDecimal> prices = catalog.prices();

        assertSoftly(softly -> {
            softly.assertThat(names)
                    .as("products ordered by price")
                    .hasSize(expectedProductCount)
                    .startsWith(expectedCheapestProduct)
                    .endsWith(expectedMostExpensiveProduct);
            softly.assertThat(prices)
                    .as("prices sorted low to high")
                    .hasSize(expectedProductCount)
                    .isSortedAccordingTo(Comparator.naturalOrder());
            if (!prices.isEmpty()) {
                softly.assertThat(prices.get(0))
                        .as("lowest price")
                        .isEqualByComparingTo(expectedLowestPrice);
                softly.assertThat(prices.get(prices.size() - 1))
                        .as("highest price")
                        .isEqualByComparingTo(expectedHighestPrice);
            }
        });
    }
}
