# TestMu AI Selenium Playground automation

This is a standalone Maven + Java 21 + Selenium 4 + TestNG project.

## Run
**Test Level Parallel Execution:**
 update `src/test/resources/testng.xml` with parameters 
 `browser` (`chrome`, `firefox`, or `edge`) and `os` (`windows` or `macos`), 
 then run:
mvn test

**Class Level Parallel Execution:**
```
 update `src/test/resources/testNgClasses.xml` with parameters 
 `browser` (`chrome`, `firefox`, or `edge`) and `os` (`windows` or `macos`), 
 then run:
mvn test

The suite runs two independent scenario in parallel mode. Parallel execution at Class level.

**Screenshot:**

<img width="1919" height="998" alt="testMuParallelExecution" src="https://github.com/user-attachments/assets/6acf5b7b-3cd9-4ca8-ad9f-691bb84d4a38" />

