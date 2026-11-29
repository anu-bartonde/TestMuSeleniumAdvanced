package com.testmu.playground.tests;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.testmu.playground.config.DriverManager;
import com.testmu.playground.pages.DownloadProgressPage;
import com.testmu.playground.pages.DynamicDataPage;
import com.testmu.playground.pages.FileUploadPage;
import com.testmu.playground.pages.PlaygroundPage;
import com.testmu.playground.pages.SlidersPage;
import com.testmu.playground.pages.TableSortPage;
import utils.DomDumper;

public class PlaygroundWidgetsScenarioTest {
    private WebDriver driver;
    private PlaygroundPage playground;

    @BeforeClass(alwaysRun = true)
    @Parameters({"platform", "browser","browserVersion", "os", "gridUrl"})
    public void setUp(String platform, String browser, String browserVersion, String os, @Optional("") String gridUrl) {
        DriverManager.startDriver(platform,browser, browserVersion, os, gridUrl);
        driver = DriverManager.getDriver();
        playground = new PlaygroundPage(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverManager.stopDriver();
    }

    @Test(timeOut = 180_000)
    public void verifySlidersProgressSortingUploadAndDynamicData() throws Exception {
        openDemoAndDump("Drag & Drop Sliders", "widgets-sliders");
        Assert.assertEquals(new SlidersPage(driver).moveSliderTo(95), "95",
                "The displayed slider value should be 95.");

        openDemoAndDump("JQuery Download Progress bars", "widgets-progress");
        Assert.assertEquals(new DownloadProgressPage(driver).downloadAndWaitForCompletion(), "Complete!",
                "The download should report completion after reaching 100%.");

        openDemoAndDump("Table Sort & Search", "widgets-table");
        List<List<String>> rows = new TableSortPage(driver).sortByAgeAndReadVisibleRows();
        Assert.assertTrue(rows.size() > 1, "There should be multiple visible rows to verify sorting.");
        Integer previousAge = null;
        for (List<String> row : rows) {
            Assert.assertEquals(row.size(), 4, "Every visible row should have all four columns.");
            int age = Integer.parseInt(row.get(3));
            if (previousAge != null) {
                Assert.assertTrue(previousAge <= age,
                        "Ages must be ascending: " + previousAge + " followed by " + age);
            }
            previousAge = age;
        }

        openDemoAndDump("Upload File Demo", "widgets-upload");
        Assert.assertEquals(new FileUploadPage(driver).upload(
                Path.of("src", "test", "resources", "upload-fixture.pdf")), "File Successfully Uploaded",
                "The upload should report success.");

        openDemoAndDump("Dynamic Data Loading", "widgets-dynamic-data");
        String loadedData = new DynamicDataPage(driver).loadAndReadData();
        Assert.assertFalse(loadedData.isBlank(), "Dynamically loaded data must not be empty.");
    }

    private void openDemoAndDump(String linkText, String dumpName) throws IOException {
        playground.open();
        playground.openDemo(linkText);
        DomDumper.savePageSource(driver, dumpName);
    }
}
