package com.testmu.playground.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicDataPage extends BasePage {
    private final By loadData = By.id("save");
    private final By loadedContent = By.id("loading");
    private final By loadedImage = By.cssSelector("#loading img");

    public DynamicDataPage(WebDriver driver) {
        super(driver);
    }

    public String loadAndReadData() {
        wait.until(ExpectedConditions.elementToBeClickable(loadData)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(loadedImage));
        return wait.until(currentDriver -> {
            String content = currentDriver.findElement(loadedContent).getText().trim();
            return content.isEmpty() ? null : content;
        });
    }
}
