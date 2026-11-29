package com.testmu.playground.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class DownloadProgressPage extends BasePage {
    private final By startDownload = By.id("downloadButton");
    private final By progressBar = By.id("progressbar");
    private final By completionMessage = By.className("progress-label");

    public DownloadProgressPage(WebDriver driver) {
        super(driver);
    }

    public String downloadAndWaitForCompletion() {
        wait.until(ExpectedConditions.elementToBeClickable(startDownload)).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(StaleElementReferenceException.class)
                .until(currentDriver -> "100".equals(currentDriver.findElement(progressBar)
                        .getDomAttribute("aria-valuenow")));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completionMessage)).getText().trim();
    }
}
