package com.testmu.playground.pages;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TableSortPage extends BasePage {
    private final By positionHeading = By.xpath("//table[@id='example']//th[normalize-space()='Position']");
    private final By ageHeading = By.cssSelector("#example thead th:last-child");
    private final By visibleRows = By.cssSelector("#example tbody tr");
    private final By cells = By.tagName("td");

    public TableSortPage(WebDriver driver) {
        super(driver);
    }

    public List<List<String>> sortByAgeAndReadVisibleRows() {
        WebElement position = wait.until(ExpectedConditions.visibilityOfElementLocated(positionHeading));
        WebElement age = wait.until(ExpectedConditions.elementToBeClickable(
                with(ageHeading).toRightOf(position)));
        age.click();
        wait.until(currentDriver -> "ascending".equals(age.getDomAttribute("aria-sort")));
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(visibleRows)).stream()
                .filter(WebElement::isDisplayed)
                .map(row -> row.findElements(cells).stream()
                        .map(cell -> cell.getText().trim()).toList())
                .toList();
    }
}
