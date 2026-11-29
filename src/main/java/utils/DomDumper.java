package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.WebDriver;

public final class DomDumper {
    private DomDumper() {
    }

    public static void savePageSource(WebDriver driver, String pageName) throws IOException {
        String html = driver.getPageSource();
        Path outputDirectory = Paths.get("dom-dumps");
        Files.createDirectories(outputDirectory);
        Path file = outputDirectory.resolve(pageName + ".html");
        Files.writeString(file, html);
        System.out.println("Saved: " + file.toAbsolutePath());
    }
}
