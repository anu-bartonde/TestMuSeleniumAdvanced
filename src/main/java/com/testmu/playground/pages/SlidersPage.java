package com.testmu.playground.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SlidersPage extends BasePage {
    private final By sliderInput = By.cssSelector("#slider3 input[type='range']");
    private final By displayedValue = By.id("rangeSuccess");

    public SlidersPage(WebDriver driver) {
        super(driver);
    }

    public String moveSliderTo(int target) {
        WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(sliderInput));
        int minimum = Integer.parseInt(slider.getDomAttribute("min"));
        int maximum = Integer.parseInt(slider.getDomAttribute("max"));
        if (target < minimum || target > maximum) {
            throw new IllegalArgumentException("Slider target is outside its range: " + target);
        }
        int width = slider.getSize().getWidth();
        double trackWidth = width - slider.getSize().getHeight();
        double pixelsPerValue = trackWidth / (maximum - minimum);
        double midpoint = (minimum + maximum) / 2.0;
        int[] targetOffset = {(int) Math.round((target - midpoint) * pixelsPerValue)};
        int[] bounds = {-width / 2, width / 2};
        // Grab the thumb, not the track center; correct for native browser thumb geometry.
        wait.until(currentDriver -> {
            int current = Integer.parseInt(slider.getDomProperty("value"));
            if (current == target) {
                return true;
            }
            int startOffset = (int) Math.round((current - midpoint) * pixelsPerValue);
            new Actions(driver).moveToElement(slider, startOffset, 0).clickAndHold()
                    .moveByOffset(targetOffset[0] - startOffset, 0).release().perform();
            int actual = Integer.parseInt(slider.getDomProperty("value"));
            if (actual < target) {
                bounds[0] = targetOffset[0];
            } else if (actual > target) {
                bounds[1] = targetOffset[0];
            }
            int correctedOffset = targetOffset[0] + (int) Math.round((target - actual) * pixelsPerValue);
            targetOffset[0] = correctedOffset > bounds[0] && correctedOffset < bounds[1]
                    ? correctedOffset : (bounds[0] + bounds[1]) / 2;
            return actual == target;
        });
        return wait.until(ExpectedConditions.visibilityOfElementLocated(displayedValue)).getText().trim();
    }
}
