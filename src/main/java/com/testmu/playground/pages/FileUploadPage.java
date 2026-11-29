package com.testmu.playground.pages;

import java.nio.file.Files;
import java.nio.file.Path;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.service.DriverCommandExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FileUploadPage extends BasePage {
    private final By fileInput = By.cssSelector("input[type='file']");
    private final By uploadMessage = By.id("error");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public String upload(Path file) {
        Path absoluteFile = file.toAbsolutePath().normalize();
        if (!Files.isRegularFile(absoluteFile)) {
            throw new IllegalArgumentException("Upload fixture does not exist: " + absoluteFile);
        }
        // Local drivers share RemoteWebDriver's base type but do not support Grid file transfer.
        if (driver instanceof RemoteWebDriver remote
                && !(remote.getCommandExecutor() instanceof DriverCommandExecutor)) {
            remote.setFileDetector(new LocalFileDetector());
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(fileInput))
                .sendKeys(absoluteFile.toString());
        return wait.until(currentDriver -> {
            String message = currentDriver.findElement(uploadMessage).getText().trim();
            return message.isEmpty() ? null : message;
        });
    }
}
