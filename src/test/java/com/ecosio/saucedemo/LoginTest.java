package com.ecosio.saucedemo;

import com.ecosio.saucedemo.model.Products;
import com.ecosio.saucedemo.model.User;
import com.ecosio.saucedemo.pages.InventoryPage;
import com.ecosio.saucedemo.pages.LoginPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Tag("e2e")
@DisplayName("Login")
public final class LoginTest extends BaseTest {

    @Test
    @DisplayName("A standard user reaches the product catalog")
    void standardUserReachesTheCatalog() {
        String expectedCatalogTitle = "Products";
        int expectedProductCount = 6;
        String expectedCatalogProduct = Products.BACKPACK;

        InventoryPage catalog = loginAs(User.standard());

        assertSoftly(softly -> {
            softly.assertThat(catalog.title())
                    .as("catalog title")
                    .isEqualTo(expectedCatalogTitle);
            softly.assertThat(catalog.productNames())
                    .as("catalog products")
                    .hasSize(expectedProductCount)
                    .contains(expectedCatalogProduct);
            softly.assertThat(catalog.cartCount())
                    .as("cart starts empty")
                    .isZero();
        });
    }

    @Test
    @DisplayName("A locked-out user is rejected")
    void lockedOutUserIsRejected() {
        String expectedLockoutError = "Epic sadface: Sorry, this user has been locked out.";
        String catalogPath = "inventory.html";

        LoginPage loginPage = new LoginPage().open().submit(User.lockedOut());

        assertSoftly(softly -> {
            softly.assertThat(loginPage.errorMessage())
                    .as("locked-out error")
                    .isEqualTo(expectedLockoutError);
            softly.assertThat(loginPage.showsLoginForm())
                    .as("login form stays visible")
                    .isTrue();
            softly.assertThat(loginPage.url())
                    .as("url stays off the catalog")
                    .doesNotContain(catalogPath);
        });
    }

    @Test
    @DisplayName("Unknown credentials are rejected")
    void unknownCredentialsAreRejected() {
        String expectedInvalidCredentialsError = "Epic sadface: Username and password do not match any user in this service";

        User unknown = User.builder()
                .username("unknown_user")
                .password("not_the_password")
                .build();

        LoginPage loginPage = new LoginPage().open().submit(unknown);

        assertSoftly(softly -> {
            softly.assertThat(loginPage.errorMessage())
                    .as("unknown-user error")
                    .isEqualTo(expectedInvalidCredentialsError);
            softly.assertThat(loginPage.showsLoginForm())
                    .as("login form stays visible")
                    .isTrue();
        });
    }

    @Test
    @DisplayName("A signed-in user can log out")
    void signedInUserCanLogOut() {
        String catalogPath = "inventory.html";

        LoginPage loginPage = loginAs(User.standard()).logout();

        assertSoftly(softly -> {
            softly.assertThat(loginPage.showsLoginForm())
                    .as("login form after logout")
                    .isTrue();
            softly.assertThat(loginPage.url())
                    .as("url stays off the catalog")
                    .doesNotContain(catalogPath);
        });
    }
}
