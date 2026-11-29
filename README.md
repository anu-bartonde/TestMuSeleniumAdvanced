# TestMu AI Selenium Playground automation

This is a standalone Maven + Java 21 + Selenium 4 + TestNG project. It is separate from the existing repository.

## Run

Edit `src/test/resources/testng.xml` to choose the `browser` (`chrome`, `firefox`, or `edge`) and `os` (`windows` or `macos`), then run:

```powershell
mvn test
```

The suite runs two independent scenario classes in parallel. Each scenario has a
180-second TestNG timeout. Explicit waits are 15 seconds and the page-load timeout
is 30 seconds. WebDriver instances are stored in a `ThreadLocal`, and browsers are
maximized immediately after launch.

## Widget scenario

`src/test/java/com/testmu/playground/tests/PlaygroundWidgetsScenarioTest.java`
covers the following flow with locators and interactions in separate page objects:

- Drag a slider to 95 using `Actions` and runtime slider dimensions, correcting
  native thumb rounding without hard-coded pixel offsets.
- Start the JQuery download and wait for 100% with a 15-second `FluentWait`,
  polling every 500 ms and ignoring `StaleElementReferenceException`; verify `Complete!`.
- Sort by Age using a relative locator, read every visible row and all its cells,
  and verify ages are numerically ascending.
- Upload the repository's `src/test/resources/upload-fixture.pdf` and verify
  `File Successfully Uploaded`. The demo accepts PDF and image files, not plain text.
- Load dynamic data and wait for its image and non-empty text.

The page objects use ID, CSS, XPath, class name, tag name and relative locators;
home-page navigation uses link text. `DomDumper.savePageSource` writes each demo
to `dom-dumps/widgets-*.html` before interaction.

For the widget scenario, leave `gridUrl` empty in `src/test/resources/testng.xml`
to use a local browser. Set it to your Selenium Grid endpoint to use
`RemoteWebDriver`, with `browser` and `os` supplying its capabilities. Supported
Grid OS values are `windows`, `macos` and `linux`. Remote uploads use
`LocalFileDetector` to transfer the local fixture to the Grid. The original
window/alerts/iframe/Shadow DOM scenario continues to use a local driver.

Run through Maven to preserve the TestNG XML parameters; running the individual
method from the IDE without suite parameters will fail setup.

The Shadow DOM element screenshot is written to `screenshots/shadow-dom-section.png` in this standalone project when the test reaches and verifies that step.

## Validation

Both scenarios have passed against the live playground using local Chrome on
Windows. Grid execution requires an available endpoint and has not been verified
in this environment.
