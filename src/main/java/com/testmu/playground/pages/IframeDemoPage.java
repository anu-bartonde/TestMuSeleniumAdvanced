package com.testmu.playground.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class IframeDemoPage extends BasePage {
    private final By iframe = By.id("iFrame1");
    private final By editableContent = By.cssSelector("input, textarea, [contenteditable='true']");
    private final By outsideHeading = By.cssSelector("h1");

    public IframeDemoPage(WebDriver driver) {
        super(driver);
    }

    public String enterTextInsideFrame(String text) {
        WebElement frameElement = wait.until(ExpectedConditions.presenceOfElementLocated(iframe));
        driver.switchTo().frame(frameElement);
        WebElement editable = wait.until(currentDriver -> {
            List<WebElement> candidates = currentDriver.findElements(editableContent);
            return candidates.stream()
                    .filter(WebElement::isDisplayed)
                    .filter(WebElement::isEnabled)
                    .findFirst()
                    .orElse(null);
        });
        editable.clear();
        editable.sendKeys(text);
        return editable.getAttribute("value") != null
                ? editable.getAttribute("value")
                : (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent", editable);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public boolean isOutsideHeadingVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(outsideHeading)).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException exception) {
            throw new NoSuchElementException("The page heading outside the iframe did not become visible.", exception);
        }
    }
}
