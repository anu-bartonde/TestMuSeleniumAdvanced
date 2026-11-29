package com.testmu.playground.tests;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.testmu.playground.config.DriverManager;
import com.testmu.playground.pages.IframeDemoPage;
import com.testmu.playground.pages.JavaScriptAlertsPage;
import com.testmu.playground.pages.PlaygroundPage;
import com.testmu.playground.pages.ShadowDomPage;
import utils.DomDumper;

public class PlaygroundScenarioTest {
    private static final String PROMPT_NAME = "Selenium User";
    private static final String IFRAME_TEXT = "Iframe interaction verified";
    private static final String SHADOW_NAME = "Shadow User";
    private static final String SHADOW_EMAIL = "shadow.user@example.test";

    private WebDriver driver;
    private String operatingSystem;
    private PlaygroundPage playground;

    @BeforeClass(alwaysRun = true)
    @Parameters({"browser", "os"})
    public void setUp(String browser, String os) {
        operatingSystem = os;
        DriverManager.startDriver(browser);
        driver = DriverManager.getDriver();
        playground = new PlaygroundPage(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverManager.stopDriver();
    }

    @Test(timeOut = 180_000)
    public void verifyPlaygroundWindowAlertsIframeAndShadowDom() throws Exception {
        playground.open();
        DomDumper.savePageSource(driver, "playground-home");

        String parentHandle = driver.getWindowHandle();
        playground.openTableSortAndSearchInNewTab(operatingSystem);
        new WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                .until(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> handles = new ArrayList<>(driver.getWindowHandles());
        System.out.println("Window handles: " + handles);
        Assert.assertEquals(handles.size(), 2, "Exactly two windows should be open.");

        String newTabHandle = handles.stream()
                .filter(handle -> !handle.equals(parentHandle))
                .findFirst()
                .orElseThrow(() -> new AssertionError("The newly opened tab handle was not found."));
        driver.switchTo().window(newTabHandle);
        new PlaygroundPage(driver).waitForDocumentReady();
        Assert.assertTrue(driver.getCurrentUrl().contains(PlaygroundPage.TABLE_SORT_PATH),
                "The new tab should open the Table Sort & Search demo.");
        driver.close();
        driver.switchTo().window(parentHandle);
        Assert.assertEquals(driver.getWindowHandles().size(), 1, "Only the parent window should remain.");

        playground.openDemo("Javascript Alerts");
        DomDumper.savePageSource(driver, "javascript-alerts");
        JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage(driver);
        Assert.assertTrue(alertsPage.dismissConfirm().contains("Cancel"),
                "The confirm result should report that the dialog was dismissed.");
        Assert.assertTrue(alertsPage.acceptPrompt(PROMPT_NAME).contains(PROMPT_NAME),
                "The prompt result should contain the entered name.");

        playground.open();
        playground.openDemo("iFrame Demo");
        DomDumper.savePageSource(driver, "iframe-demo");
        IframeDemoPage iframePage = new IframeDemoPage(driver);
        Assert.assertEquals(iframePage.enterTextInsideFrame(IFRAME_TEXT), IFRAME_TEXT,
                "The text entered inside the iframe should be retained.");
        iframePage.switchToDefaultContent();
        Assert.assertTrue(iframePage.isOutsideHeadingVisible(),
                "An element outside the iframe should be accessible after returning to default content.");

        playground.open();
        playground.openDemo("Shadow DOM");
        DomDumper.savePageSource(driver, "shadow-dom");
        ShadowDomPage shadowDomPage = new ShadowDomPage(driver);
        shadowDomPage.enterValues(SHADOW_NAME, SHADOW_EMAIL);
        Assert.assertEquals(shadowDomPage.getNameValue(), SHADOW_NAME);
        Assert.assertEquals(shadowDomPage.getEmailValue(), SHADOW_EMAIL);
        shadowDomPage.saveSectionScreenshot(
                Path.of("screenshots", "shadow-dom-section.png").toAbsolutePath());
    }
}
