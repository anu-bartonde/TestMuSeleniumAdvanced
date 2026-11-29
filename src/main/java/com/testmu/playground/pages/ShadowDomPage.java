package com.testmu.playground.pages;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ShadowDomPage extends BasePage {
    private final By shadowHost = By.cssSelector("shadow-signup-form");
    private final By nameInput = By.cssSelector("input[type='text']");
    private final By emailInput = By.cssSelector("input[type='email']");

    private WebElement section;

    public ShadowDomPage(WebDriver driver) {
        super(driver);
    }

    public void enterValues(String name, String email) {
        section = wait.until(ExpectedConditions.visibilityOfElementLocated(shadowHost));
        SearchContext shadowRoot = section.getShadowRoot();
        WebElement nameField = shadowRoot.findElement(nameInput);
        WebElement emailField = shadowRoot.findElement(emailInput);
        nameField.clear();
        nameField.sendKeys(name);
        emailField.clear();
        emailField.sendKeys(email);
        emailField.sendKeys(Keys.HOME);
    }

    public String getNameValue() {
        return section.getShadowRoot().findElement(nameInput).getAttribute("value");
    }

    public String getEmailValue() {
        return section.getShadowRoot().findElement(emailInput).getAttribute("value");
    }

    public void saveSectionScreenshot(Path destination) throws IOException {
        if (section == null) {
            throw new IllegalStateException("Enter the shadow-root values before capturing the section.");
        }
        Files.createDirectories(destination.getParent());
        Files.copy(section.getScreenshotAs(OutputType.FILE).toPath(), destination,
                StandardCopyOption.REPLACE_EXISTING);
    }
}
