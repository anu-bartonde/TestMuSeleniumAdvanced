package com.testmu.playground.config;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public final class DriverManager {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void startDriver(String browser) {
        startDriver(browser, "", "");
    }

    public static void startDriver(String browser, String os, String gridUrl) {
       ChromeOptions chromeOptions;
        if (!gridUrl.isBlank()) {
            MutableCapabilities options = switch (browser.toLowerCase(Locale.ROOT)) {
                case "chrome":
                    ChromeOptions chromeOptions1 = new ChromeOptions();
chromeOptions1.setPlatformName("Windows 10");
chromeOptions1.setBrowserVersion("dev");
HashMap<String, Object> ltOptions = new HashMap<String, Object>();
ltOptions.put("username", "anuradhabartonde");
ltOptions.put("accessKey", "LT_ElVMyyIFljeAq4VOxKTGuwdLn5UoAH8oRVf4DHEnqC158kj");
ltOptions.put("project", "PlaygroundWidgetsScenarioTest");
ltOptions.put("w3c", true);
ltOptions.put("plugin", "java-java");
chromeOptions1.setCapability("LT:Options", ltOptions);

                case "firefox" : new FirefoxOptions();
                case "edge" : new EdgeOptions();
                default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
            };
            String platform = switch (os.toLowerCase(Locale.ROOT)) {
                case "windows" -> "windows";
                case "macos" -> "mac";
                case "linux" -> "linux";
                default -> throw new IllegalArgumentException("Unsupported Grid OS: " + os);
            };
            options.setCapability("platformName", platform);
            try {
                WebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
                configureDriver(driver);
            } catch (MalformedURLException exception) {
                throw new IllegalArgumentException("Invalid Grid URL: " + gridUrl, exception);
            }
            return;
        }
        WebDriver driver = switch (browser.toLowerCase(Locale.ROOT)) {
            case "chrome" -> new ChromeDriver(chromeOptions);
            case "firefox" -> new FirefoxDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Use chrome, firefox, or edge.");
        };
        configureDriver(driver);
    }

    private static void configureDriver(WebDriver driver) {
        DRIVER.set(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver has not been started for this thread.");
        }
        return driver;
    }

    public static void stopDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
