# Contributing to Playwrite-Java Automation

We love contributions! Here's how to get started.

## Getting Started

### 1. Setup Development Environment
```bash
# Clone repository
git clone https://github.com/YOUR_USERNAME/Playwrite-Java-Automation.git
cd Playwrite-Java-Automation

# Install dependencies
mvn clean install

# Install browsers
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### 2. Create Feature Branch
```bash
git checkout -b feature/your-feature
```

### 3. Add Tests
```bash
# Add your test class in src/test/java/com/automation/tests/

# Run tests
mvn test

# Run specific test
mvn test -Dtest=YourTestClass

# Run with specific browser
mvn test -Dbrowser=firefox
```

### 4. Code Quality
```bash
# Run code analysis
mvn clean verify

# Check test coverage
mvn clean test jacoco:report
```

---

## Guidelines

### Test Writing
- Use Page Object Model
- One test = one business outcome
- Avoid hardcoded waits
- Use meaningful assertion messages
- Add @Tags for categorization

### Page Objects
- Keep locators centralized
- Use fluent/builder patterns
- Document expected elements
- Handle waits appropriately

### Naming Conventions
- Tests: `test<Feature><Scenario>`
- Methods: `camelCase`
- Classes: `PascalCase`
- Constants: `UPPER_SNAKE_CASE`

---

## PR Process

1. **Fork & Branch**
   ```bash
   git checkout -b feature/amazing-feature
   ```

2. **Commit with Messages**
   ```bash
   git commit -m "test: add new smoke test for checkout flow"
   ```

3. **Push & Submit PR**
   ```bash
   git push origin feature/amazing-feature
   ```

4. **Wait for CI/CD**
   - Tests must pass on all browsers
   - Code quality checks complete

---

## Questions?
- Open issue for bugs/features
- Check existing issues
- Start GitHub discussion

Thank you! 🙏

