package com.ecosio.saucedemo;

import com.ecosio.driver.DriverManager;
import com.ecosio.saucedemo.model.User;
import com.ecosio.saucedemo.pages.InventoryPage;
import com.ecosio.saucedemo.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    @BeforeEach
    void startBrowser() {
        DriverManager.start();
    }

    @AfterEach
    void stopBrowser() {
        DriverManager.quit();
    }

    protected InventoryPage loginAs(User user) {
        return new LoginPage().open().login(user);
    }
}
