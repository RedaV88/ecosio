package com.ecosio.saucedemo.pages;

import com.ecosio.config.Configuration;
import com.ecosio.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.refreshed;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

abstract class BasePage {

    @FindBy(xpath = "//span[@data-test='title']")
    private WebElement pageTitle;

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverManager.get();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Configuration.timeoutSeconds()));
    }

    protected final void initElements() {
        PageFactory.initElements(driver, this);
    }

    protected void waitForHeading(String expected) {
        wait.until(refreshed(driver -> expected.equals(normalize(pageTitle.getText()))));
    }

    protected String heading() {
        return text(pageTitle);
    }

    protected WebElement visible(WebElement element) {
        return wait.until(refreshed(visibilityOf(element)));
    }

    protected void click(WebElement element) {
        click(elementToBeClickable(element));
    }

    protected void click(ExpectedCondition<WebElement> clickable) {
        wait.until(refreshed(clickable)).click();
    }

    protected void type(WebElement element, String value) {
        WebElement field = wait.until(refreshed(elementToBeClickable(element)));
        field.clear();
        field.sendKeys(value);
        wait.until(refreshed(driver -> value.equals(element.getDomProperty("value"))));
    }

    protected String text(WebElement element) {
        return normalize(visible(element).getText());
    }

    private static String normalize(String raw) {
        return raw == null ? "" : raw.trim().replaceAll("\\s+", " ");
    }
}
