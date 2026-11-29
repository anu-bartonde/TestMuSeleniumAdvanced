package com.testmu.playground.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {
    private final By confirmButton = By.xpath("//p[contains(normalize-space(.), 'Confirm box:')]/button");
    private final By confirmResult = By.id("confirm-demo");
    private final By promptButton = By.xpath("//p[contains(normalize-space(.), 'Prompt box:')]/button");
    private final By promptResult = By.id("prompt-demo");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public String dismissConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmResult)).getText();
    }

    public String acceptPrompt(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(promptButton)).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(name);
        alert.accept();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(promptResult)).getText();
    }
}
