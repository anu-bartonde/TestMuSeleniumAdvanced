package com.testmu.playground.config;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public final class DriverManager {
	private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

	private DriverManager() {
	}

	public static void startDriver(String browser) {
		startDriver(browser,"", "");
	}

	public static void startDriver(String browser, String browserVersion,String os) {
			HashMap<String, Object> ltOptions1 = new HashMap<String, Object>();
			ltOptions1.put("w3c", true);
			ltOptions1.put("plugin", "java-java");
			ltOptions1.put("build", "TestMu RemoteWebDriver Build");
			ltOptions1.put("name", "Parallel Execution at class level Test 29 NovTest 2");
			ltOptions1.put("video", true);
			ltOptions1.put("network", true);
			ltOptions1.put("console", true);
			
			String gridUrl="https://@hub.lambdatest.com/wd/hub";
			
			switch (browser.toLowerCase(Locale.ROOT)) {
			case "chrome":
				ChromeOptions options = new ChromeOptions();
				options.setPlatformName(os);
				options.setBrowserVersion(browserVersion);
				options.setCapability("LT:Options", ltOptions1);
				try {
					WebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(),options);			
					configureDriver(driver);
				} catch (MalformedURLException exception) {
					throw new IllegalArgumentException("Invalid Grid URL: " + gridUrl, exception);
				}
				return;

			case "firefox" :
			FirefoxOptions fOptions = new FirefoxOptions();
			fOptions.setPlatformName(os);
			fOptions.setBrowserVersion(browserVersion);
			fOptions.setCapability("LT:Options", ltOptions1);
			try {
				WebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(),fOptions);
				configureDriver(driver);
			} catch (MalformedURLException exception) {
				throw new IllegalArgumentException("Invalid Grid URL: " + gridUrl, exception);
			}
			return;
			case "edge" :
			EdgeOptions edgeOptions = new EdgeOptions();
			edgeOptions.setPlatformName(os);
			edgeOptions.setBrowserVersion(browserVersion);
			edgeOptions.setCapability("LT:Options", ltOptions1);
			try {
				WebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(),edgeOptions);
				configureDriver(driver);
			} catch (MalformedURLException exception) {
				throw new IllegalArgumentException("Invalid Grid URL: " + gridUrl, exception);
			}
			return;
			default : throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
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
