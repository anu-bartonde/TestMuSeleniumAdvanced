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

<img width="1919" height="998" alt="testMuParallelExecutionStarted" src="https://github.com/user-attachments/assets/d651a4d0-fa78-4f86-893a-3558f72f5c64" />
<img width="1917" height="998" alt="testMuParallelExecutionPassed" src="https://github.com/user-attachments/assets/65abe8f7-7eed-447a-9e71-c7ad4abe84f5" />



