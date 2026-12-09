package com.ecosio.saucedemo;

import com.ecosio.saucedemo.model.CheckoutInformation;
import com.ecosio.saucedemo.model.Products;
import com.ecosio.saucedemo.model.User;
import com.ecosio.saucedemo.pages.CheckoutCompletePage;
import com.ecosio.saucedemo.pages.CheckoutInformationPage;
import com.ecosio.saucedemo.pages.CheckoutOverviewPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Tag("e2e")
@DisplayName("Checkout")
public final class CheckoutTest extends BaseTest {

    @Test
    @DisplayName("A shopper can buy two products")
    void shopperCanCompleteAnOrder() {
        List<String> expectedOrderItems = List.of(Products.BACKPACK, Products.BIKE_LIGHT);
        String expectedPaymentMethod = "SauceCard #31337";
        String expectedShippingMethod = "Free Pony Express Delivery!";
        String expectedItemTotal = "Item total: $39.98";
        String expectedTax = "Tax: $3.20";
        String expectedOrderTotal = "Total: $43.18";

        CheckoutInformation customer = CheckoutInformation.builder()
                .firstName("Ada")
                .lastName("Lovelace")
                .postalCode("1010")
                .build();

        CheckoutOverviewPage overview = loginAs(User.standard())
                .addToCart(Products.BACKPACK)
                .addToCart(Products.BIKE_LIGHT)
                .openCart()
                .checkout()
                .continueWith(customer);

        assertSoftly(softly -> {
            softly.assertThat(overview.itemNames())
                    .as("overview items")
                    .containsExactlyElementsOf(expectedOrderItems);
            softly.assertThat(overview.payment())
                    .as("payment")
                    .isEqualTo(expectedPaymentMethod);
            softly.assertThat(overview.shipping())
                    .as("shipping")
                    .isEqualTo(expectedShippingMethod);
            softly.assertThat(overview.itemTotal())
                    .as("item total")
                    .isEqualTo(expectedItemTotal);
            softly.assertThat(overview.tax())
                    .as("tax")
                    .isEqualTo(expectedTax);
            softly.assertThat(overview.total())
                    .as("order total")
                    .isEqualTo(expectedOrderTotal);
        });

        String expectedConfirmationHeading = "Thank you for your order!";
        String expectedConfirmationMessage = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
        CheckoutCompletePage complete = overview.finish();
        assertSoftly(softly -> {
            softly.assertThat(complete.heading())
                    .as("confirmation heading")
                    .isEqualTo(expectedConfirmationHeading);
            softly.assertThat(complete.message())
                    .as("confirmation message")
                    .isEqualTo(expectedConfirmationMessage);
        });
    }

    @Test
    @DisplayName("Checkout requires a first name")
    void checkoutRequiresCustomerInformation() {
        String expectedFirstNameError = "Error: First Name is required";

        CheckoutInformationPage checkout = loginAs(User.standard())
                .addToCart(Products.ONESIE)
                .openCart()
                .checkout();

        checkout.continueWithoutInformation();

        assertSoftly(softly ->
                softly.assertThat(checkout.errorMessage())
                        .as("missing first name")
                        .isEqualTo(expectedFirstNameError));
    }
}
