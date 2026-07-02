# Playwright Framework Architecture

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    Test Classes                            │
│           (LoginTests, SearchTests, etc)                   │
└─────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────┐
│                    Base Test Class                         │
│         (Setup/Teardown, Common Methods)                  │
└─────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────┐
│                Page Object Models                          │
│      (LoginPage, HomePage, SearchPage)                    │
└─────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────┐
│                    Base Page Class                         │
│         (Common Element Methods)                           │
└─────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────┐
│              Playwright Factory                            │
│          (Browser Management, Setup)                       │
└─────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────┐
│            Playwright WebDriver                            │
│              (Browser Automation)                          │
└─────────────────────────────────────────────────────────────┘
```

## Data Flow Diagram

```
Test Execution
    ↓
BaseTest.setUp()
    ↓
PlaywrightFactory.initializeBrowser()
    ├─ Create Playwright instance
    ├─ Launch browser
    ├─ Create context
    └─ Create page
    ↓
Test Method Executes
    ├─ Create page object
    ├─ Perform actions
    ├─ Verify results
    └─ Take screenshots
    ↓
BaseTest.tearDown()
    ↓
PlaywrightFactory.closeBrowser()
    ├─ Close page
    ├─ Close context
    ├─ Close browser
    └─ Close Playwright
    ↓
TestListener
    ├─ Log results
    ├─ Save screenshots
    └─ Generate reports
```

## Layer Architecture

### 1. Test Layer
Contains test cases that define what to test
- LoginTests: Authentication tests
- SearchTests: Search functionality
- NavigationTests: Navigation flows

### 2. Page Object Layer
Encapsulates page elements and interactions
- LoginPage: Login page elements
- HomePage: Home page elements
- SearchPage: Search page elements

### 3. Base Layer
Provides common functionality
- BaseTest: Setup/teardown
- BasePage: Common element methods

### 4. Core Layer
Manages browser automation
- PlaywrightFactory: Browser management
- ConfigurationManager: Configuration

### 5. Utility Layer
Provides helper functions
- TestDataUtil: Test data generation
- AssertionUtil: Custom assertions
- WaitUtil: Wait mechanisms

## Design Patterns Used

### 1. Page Object Model
- Encapsulate page elements
- Reuse page object instances
- Reduce code duplication

### 2. Factory Pattern
- PlaywrightFactory creates browser instances
- Centralized browser management
- Easy to add new browsers

### 3. Base Class Pattern
- BaseTest for test setup/teardown
- BasePage for common methods
- Inheritance-based code reuse

### 4. Listener Pattern
- TestListener listens to test events
- Captures screenshots on failure
- Generates reports

## Test Execution Flow

```
1. Maven test command
2. Load testng.xml configuration
3. Create test instances
4. For each test:
   a. Execute @BeforeClass (BaseTest.setUp)
       - Initialize Playwright
       - Launch browser
       - Create page context
   b. Execute test method
   c. Execute @AfterClass (BaseTest.tearDown)
       - Close browser
       - Cleanup resources
5. TestListener catches events
   - onTestStart: Log test start
   - onTestSuccess: Log success
   - onTestFailure: Take screenshot, log failure
   - onFinish: Generate report
6. Format and display results
```

## Browser Configuration

```
PlaywrightFactory.initializeBrowser()
    ↓
Get browser type from configuration
    ↓
┌───────────────────────────────────┐
│   Browser Selection               │
├───────────────────────────────────┤
│ chromium → playwright.chromium   │
│ firefox  → playwright.firefox    │
│ webkit   → playwright.webkit     │
└───────────────────────────────────┘
    ↓
browser.launch(LaunchOptions)
    ├─ headless: true/false
    ├─ slowMo: 100ms
    └─ other options
    ↓
context = browser.newContext()
    ├─ viewportSize: 1920x1080
    ├─ recordVideo: enabled/disabled
    └─ other context options
    ↓
page = context.newPage()
```

## Element Interaction Flow

```
User Action Request
    ↓
BasePage Method (e.g., click())
    ↓
Wait for Element
    ├─ Wait for selector
    ├─ Wait for visible
    └─ Apply timeout
    ↓
Interact with Element
    ├─ Click
    ├─ Type
    ├─ Hover
    └─ Other actions
    ↓
Log Action
    ↓
Verify Result
```

## Error Handling

```
Test Execution Error
    ↓
Exception Thrown
    ↓
TestListener.onTestFailure()
    ├─ Log error
    ├─ Get exception stack trace
    └─ Take screenshot
    ↓
Screenshot Saved
    ├─ Filename: TestName_FAILED.png
    ├─ Location: test-output/screenshots/
    └─ Accessible in reports
    ↓
Test Marked as Failed
    ↓
Report Generated
```

## Configuration Management

```
ConfigurationManager.loadProperties()
    ↓
Load config.properties from classpath
    ↓
Store in Properties object
    ↓
Methods Available:
├─ getProperty(key)
├─ getIntProperty(key, default)
├─ getBooleanProperty(key, default)
└─ Convenience methods
    ├─ getBrowserName()
    ├─ getBaseUrl()
    ├─ getTimeout()
    └─ Others
```

## Parallel Execution Model

```
testng.xml with parallel="methods"
    ↓
Thread Pool (thread-count=2)
    ↓
┌─────────────────┐  ┌─────────────────┐
│   Test 1        │  │   Test 2        │
│ (Thread 1)      │  │ (Thread 2)      │
│ - Browser 1     │  │ - Browser 2     │
│ - Independent   │  │ - Independent   │
│   execution     │  │   execution     │
└─────────────────┘  └─────────────────┘
    ↓                   ↓
Wait for all threads to complete
    ↓
All results aggregated
    ↓
Generate combined report
```

## Video & Screenshot Recording

```
Browser Context Creation
    ↓
RecordVideoDir specified
    ↓
Video recording starts automatically
    ↓
┌─────────────────────────────┐
│   During Test Execution     │
│ - All interactions recorded │
│ - Screenshots on demand     │
│ - Screenshots on failure    │
└─────────────────────────────┘
    ↓
Test Completes
    ↓
┌─────────────────────────────┐
│  Recording Saved            │
│ - Video: MP4 format         │
│ - Size: 20-50MB per test    │
│ - Duration: Full test time  │
└─────────────────────────────┘
```

## Logging Architecture

```
Log Output
    ↓
┌─────────────────────────────┐
│  Logback Configuration      │
│  (logback-spring.xml)       │
└─────────────────────────────┘
    ↓
    ├─ ConsoleAppender
    │  └─ Real-time console output
    │
    └─ FileAppender
       ├─ File: logs/automation.log
       ├─ Rolling policy: Size-based
       ├─ Max size: 10MB
       └─ Max history: 10 files
```

## Performance Optimization

### 1. Browser Reuse
- Avoid creating new browsers for each test
- Share contexts when possible
- Reduce startup overhead

### 2. Parallel Execution
- Run tests concurrently
- Reduce total execution time
- Independent test data

### 3. Smart Waits
- Explicit waits (preferred)
- No unnecessary Thread.sleep()
- Configurable timeouts

### 4. Resource Cleanup
- Proper teardown
- Close pages/contexts
- Release browser resources

## Integration Points

### CI/CD Integration
```
CI/CD System
    ↓
Checkout code
    ↓
Setup Java/Maven
    ↓
mvn clean test
    ├─ Headless mode
    ├─ Single browser
    └─ No UI
    ↓
Collect results
    ├─ XML reports
    ├─ Screenshots
    └─ Logs
    ↓
Publish results
```

### Test Framework Integration
```
TestNG
    ↓
├─ Test discovery
├─ Test execution
├─ Listener invocation
└─ Report generation
    ↓
Custom Listenercancel
    └─ TestListener implementation
```

---

This architecture ensures:
✅ Scalability
✅ Maintainability
✅ Reusability
✅ Professional code quality
✅ Easy extension

