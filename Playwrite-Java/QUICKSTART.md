# Quick Start Guide - 5 Minutes

## Prerequisites
- Java 11+ installed
- Maven 3.6+ installed
- Browsers installed (Chrome/Firefox)

## Installation

### Step 1: Verify Java & Maven
```bash
java -version
mvn -version
```

### Step 2: Navigate to Project
```bash
cd C:\Users\VJamge\Playwrite-Java
```

### Step 3: Build Project
```bash
mvn clean install
```

### Step 4: Install Browsers
```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### Step 5: Run Tests
```bash
mvn test
```

## Running Specific Tests

### Run Login Tests Only
```bash
mvn test -Dtest=LoginTests
```

### Run Search Tests Only
```bash
mvn test -Dtest=SearchTests
```

### Run Navigation Tests Only
```bash
mvn test -Dtest=NavigationTests
```

### Run Single Test
```bash
mvn test -Dtest=LoginTests#testValidLogin
```

## Browser Options

### Run with Chromium (Default)
```bash
mvn test -Dbrowser=chromium
```

### Run with Firefox
```bash
mvn test -Dbrowser=firefox
```

### Run with WebKit
```bash
mvn test -Dbrowser=webkit
```

### Run Headless
```bash
mvn test -Dheadless=true
```

## View Results

### Screenshots
```bash
# Located in:
test-output/screenshots/
```

### Videos
```bash
# Located in:
test-output/videos/
```

### Logs
```bash
# Located in:
logs/automation.log
```

## Configuration

Edit `src/main/resources/config.properties` to customize:
- Browser settings
- Timeouts
- URLs
- Screenshot/video paths

## Test Structure

### Page Objects (3)
```
LoginPage      - Login page interactions
HomePage       - Home page interactions
SearchPage     - Search functionality
```

### Test Classes (4)
```
LoginTests         - 5 test cases
SearchTests        - 5 test cases
NavigationTests    - 5 test cases
Total:            15 test cases
```

## Common Commands

```bash
# Clean build
mvn clean

# Build only
mvn compile

# Run tests
mvn test

# Skip tests during build
mvn clean install -DskipTests

# View test results
# Open: test-output/report/index.html

# Check dependencies
mvn dependency:tree
```

## Project Structure

```
src/
├── main/
│   ├── java/com/automation/
│   │   ├── config/        - Configuration
│   │   ├── core/          - Base classes
│   │   ├── pages/         - Page Objects
│   │   ├── utils/         - Utilities
│   │   └── listeners/     - Test Listeners
│   └── resources/         - Config files
└── test/
    └── java/com/automation/tests/  - Test cases
```

## Data Generation

Generate test data using utilities:

```java
// Random email
String email = TestDataUtil.generateEmail();

// Random user
TestUser user = TestDataUtil.generateTestUser();

// Random password
String password = TestDataUtil.generatePassword();
```

## Troubleshooting

### Build Fails
```bash
mvn clean install -U
```

### Browsers Not Found
```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### Java Version Error
Ensure Java 11+ is installed and set as default

### Tests Timeout
Increase timeout in `config.properties`:
```properties
timeout.element=15000
timeout.page.load=45000
```

## Next Steps

1. ✅ Run `mvn test`
2. ✅ View test results
3. ✅ Check screenshots in `test-output/screenshots/`
4. ✅ Review logs in `logs/automation.log`
5. ✅ Add more test cases
6. ✅ Integrate with CI/CD

## Documentation

- **Full Guide**: README.md
- **Architecture**: ARCHITECTURE.md
- **API Reference**: API_REFERENCE.md
- **Examples**: EXAMPLES.md

---

**Happy Testing! 🚀**

