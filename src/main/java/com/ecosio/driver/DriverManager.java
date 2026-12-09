package com.ecosio.driver;

import com.ecosio.config.Configuration;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public final class  DriverManager {

    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVERS = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void start() {
        quit();
        Browser browser = Browser.from(Configuration.browser());
        boolean headless = Configuration.headless();
        LOG.info("Starting {} (headless={})", browser, headless);

        WebDriver driver = DriverFactory.create(browser, headless);
        DRIVERS.set(driver);
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Configuration.pageLoadTimeoutSeconds()));
            driver.manage().window().setSize(new Dimension(1440, 1100));
        } catch (RuntimeException ex) {
            quit();
            throw ex;
        }
    }

    public static WebDriver get() {
        WebDriver driver = DRIVERS.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not started. Call DriverManager.start() first.");
        }
        return driver;
    }

    public static void quit() {
        WebDriver driver = DRIVERS.get();
        DRIVERS.remove();
        if (driver == null) {
            return;
        }
        try {
            driver.quit();
        } catch (WebDriverException ex) {
            LOG.warn("Browser did not close cleanly: {}", ex.getMessage());
        }
    }
}
