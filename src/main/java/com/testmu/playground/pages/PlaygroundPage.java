package com.testmu.playground.pages;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PlaygroundPage extends BasePage {
    public static final String HOME_URL = "https://www.testmuai.com/selenium-playground/";
    public static final String TABLE_SORT_PATH = "/selenium-playground/table-sort-search-demo/";

    private final By tablePaginationLink = By.cssSelector("a[href$='/table-pagination-demo/']");

    public PlaygroundPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(HOME_URL);
        waitForDocumentReady();
    }

    public void openTableSortAndSearchInNewTab(String operatingSystem) {
        WebElement nearbyDemoLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(tablePaginationLink));
        By linksRightOfNearbyDemo = with(By.tagName("a")).toRightOf(nearbyDemoLink);
        WebElement link = wait.until(currentDriver -> {
            List<WebElement> relativeLinks = currentDriver.findElements(linksRightOfNearbyDemo);
            return relativeLinks.stream()
                    .filter(WebElement::isDisplayed)
                    .filter(candidate -> candidate.getText().trim().equals("Table Sort & Search"))
                    .findFirst()
                    .orElse(null);
        });
        wait.until(ExpectedConditions.elementToBeClickable(link));
        String normalizedOs = operatingSystem.toLowerCase(Locale.ROOT);
        String runtimeOs = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        Keys modifier;
        if (runtimeOs.contains("mac") && normalizedOs.contains("mac")) {
            modifier = Keys.COMMAND;
        } else if (runtimeOs.contains("win") && normalizedOs.contains("win")) {
            modifier = Keys.CONTROL;
        } else {
            throw new IllegalArgumentException("Configured OS '" + operatingSystem
                    + "' does not match the supported runtime OS '" + System.getProperty("os.name") + "'.");
        }
        new Actions(driver).keyDown(modifier).click(link).keyUp(modifier).perform();
    }

    public void openDemo(String linkText) {
        By demoLink = By.linkText(linkText);
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(demoLink)).click();
        waitForDocumentReady();
    }
}
