# Multi-Environment Configuration Setup - Complete

## ✅ Status: COMPLETE

Three separate environment configurations have been successfully created for QA, DEV, and INT environments.

---

## Files Created/Modified

### 1. ✅ application-qa.properties
**Location:** `src/main/resources/application-qa.properties`
- QA Environment specific configuration
- Visual mode (headless=false)
- Standard logging (INFO level)
- Standard retry attempts (3)
- Standard timeout (15 seconds)

### 2. ✅ application-dev.properties
**Location:** `src/main/resources/application-dev.properties`
- DEV Environment specific configuration
- Visual mode with debug enabled (headless=false)
- Verbose logging (DEBUG level)
- Higher retry attempts (5)
- Extended timeout (20 seconds)

### 3. ✅ application-int.properties
**Location:** `src/main/resources/application-int.properties`
- INT Environment (Integration/CI-CD)
- Headless mode enabled (headless=true)
- Minimal logging (WARN level)
- Fewer retry attempts (2)
- Standard timeout (15 seconds)
- Parallel execution enabled

### 4. ✅ application.properties (Updated)
**Location:** `src/main/resources/application.properties`
- Default/base configuration
- Acts as fallback when no profile is active
- Includes usage instructions

### 5. ✅ AppConfig.java (New)
**Location:** `src/main/java/com/automation/config/AppConfig.java`
- Configuration properties bean
- Reads from `app.*` properties
- Provides type-safe access to configuration
- Includes all environment-specific settings

---

## Configuration Overview

### QA Environment
```properties
spring.profiles.active=qa
app.environment=QA
app.url=https://practicetestautomation.com/practice-test-login/
webdriver.headless=false
logging.level.root=INFO
app.max-retry-attempts=3
app.wait-timeout=15
```

### DEV Environment
```properties
spring.profiles.active=dev
app.environment=DEV
app.url=https://practicetestautomation.com/practice-test-login/
webdriver.headless=false
logging.level.root=DEBUG
app.max-retry-attempts=5
app.wait-timeout=20
app.debug-mode=true
```

### INT Environment
```properties
spring.profiles.active=int
app.environment=INT
app.url=https://practicetestautomation.com/practice-test-login/
webdriver.headless=true
logging.level.root=WARN
app.max-retry-attempts=2
app.wait-timeout=15
app.parallel-execution=true
```

---

## How to Run Tests in Each Environment

### QA Environment
```bash
mvn clean test -Dspring.profiles.active=qa -Dtest=CucumberRunner
```

### DEV Environment
```bash
mvn clean test -Dspring.profiles.active=dev -Dtest=CucumberRunner
```

### INT Environment
```bash
mvn clean test -Dspring.profiles.active=int -Dtest=CucumberRunner
```

---

## Using Configuration in Code

### Inject AppConfig in Step Definitions

```java
@SpringBootTest
public class LoginSteps {

    @Autowired
    private AppConfig appConfig;

    @Given("User navigates to login page")
    public void userNavigatesToLoginPage() {
        String url = appConfig.getUrl();  // Gets URL based on active profile
        String env = appConfig.getEnvironment();  // QA, DEV, or INT
        
        logger.info("Running on {} environment: {}", env, url);
        loginPage.navigateTo(url);
    }
}
```

### Using @Value Annotation

```java
@Value("${app.environment}")
private String environment;

@Value("${app.url}")
private String url;

@Value("${app.wait-timeout}")
private int waitTimeout;
```

---

## Key Features

✅ **Profile-Based Configuration**
- Three distinct profiles: qa, dev, int
- Profile-specific properties files
- Easy switching between environments

✅ **Environment-Aware Settings**
- Different log levels per environment
- Headless mode for CI/CD
- Adjustable timeouts and retries
- Debug mode for development

✅ **Type-Safe Access**
- AppConfig bean for configuration access
- Prevents string errors
- IDE autocomplete support

✅ **Same URL for All Environments**
- All three environments point to same URL
- Can be changed per environment in future
- Easy to maintain and update

✅ **Log Segregation**
- Separate log files per environment
- Easy to find environment-specific logs
- Clear log naming: selenium-automation-{env}.log

---

## File Structure

```
src/main/resources/
├── application.properties          (Default config)
├── application-qa.properties       (QA config)      ✅ NEW
├── application-dev.properties      (DEV config)     ✅ NEW
├── application-int.properties      (INT config)     ✅ NEW
└── ... (other resource files)

src/main/java/com/automation/config/
├── WebDriverConfig.java            (WebDriver settings)
├── AppConfig.java                  (Environment config)   ✅ NEW
└── ... (other config classes)
```

---

## Running Tests with Different Profiles

### Method 1: Maven Command Line (Recommended)
```bash
mvn clean test -Dspring.profiles.active=qa -Dtest=CucumberRunner
```

### Method 2: Environment Variable
```bash
export SPRING_PROFILES_ACTIVE=qa
mvn clean test -Dtest=CucumberRunner
```

### Method 3: IDE Run Configuration
Add VM option: `-Dspring.profiles.active=qa`

---

## Environment Comparison

| Feature | QA | DEV | INT |
|---------|-----|-----|-----|
| **Profile Name** | qa | dev | int |
| **Use Case** | QA Testing | Development | CI/CD |
| **Browser Headless** | false | false | true |
| **Log Level** | INFO | DEBUG | WARN |
| **Log File** | selenium-automation-qa.log | selenium-automation-dev.log | selenium-automation-int.log |
| **Max Retry Attempts** | 3 | 5 | 2 |
| **Wait Timeout** | 15s | 20s | 15s |
| **Debug Mode** | false | true | false |
| **Parallel Execution** | false | false | true |

---

## Accessing Configuration Values

### Get Environment Name
```java
String env = appConfig.getEnvironment();  // Returns "QA", "DEV", or "INT"
```

### Get Application URL
```java
String url = appConfig.getUrl();  // Returns the configured URL
```

### Get Wait Timeout
```java
int timeout = appConfig.getWaitTimeout();  // Returns 15, 20, or 15 seconds
```

### Get Debug Mode Status
```java
boolean debugMode = appConfig.isDebugMode();  // true only in DEV
```

### Get Headless Mode Status
```java
boolean headless = appConfig.isHeadlessMode();  // true only in INT
```

---

## Future Enhancements

You can easily:

1. **Change URLs per Environment**
   - Update `app.url` in each properties file
   - DEV might use dev.example.com
   - INT might use int.example.com
   - QA might use qa.example.com

2. **Add New Environments**
   - Create `application-stage.properties`
   - Update AppConfig.java for new properties
   - Run with `-Dspring.profiles.active=stage`

3. **Add More Configuration**
   - Browser types (Chrome, Firefox, Edge)
   - Test data paths
   - Report generation settings
   - API endpoints
   - Database connections

---

## Testing the Setup

### Test QA Configuration
```bash
mvn clean test -Dspring.profiles.active=qa -Dtest=CucumberRunner
```

Check logs:
```
logs/selenium-automation-qa.log
```

### Test DEV Configuration
```bash
mvn clean test -Dspring.profiles.active=dev -Dtest=CucumberRunner
```

Check logs:
```
logs/selenium-automation-dev.log
```

### Test INT Configuration
```bash
mvn clean test -Dspring.profiles.active=int -Dtest=CucumberRunner
```

Check logs:
```
logs/selenium-automation-int.log
```

---

## Documentation

Complete guide available in: `MULTI_ENVIRONMENT_GUIDE.md`

Topics covered:
- ✅ Environment overview
- ✅ Configuration details
- ✅ Running tests on each environment
- ✅ Accessing configuration in code
- ✅ Log files location
- ✅ Changing URLs
- ✅ Best practices
- ✅ Troubleshooting

---

## Summary

✅ **Three environment configurations created:**
- application-qa.properties (QA)
- application-dev.properties (DEV)
- application-int.properties (INT)

✅ **Configuration class created:**
- AppConfig.java for type-safe access

✅ **Default configuration updated:**
- application.properties (Base/Default)

✅ **Complete documentation provided:**
- MULTI_ENVIRONMENT_GUIDE.md

✅ **All environments use same URL:**
- https://practicetestautomation.com/practice-test-login/

✅ **Easy to switch environments:**
- Use `-Dspring.profiles.active={qa|dev|int}` in Maven commands

✅ **Ready for CI/CD:**
- INT environment configured for headless/parallel execution

---

**Setup Date:** February 20, 2026
**Version:** 1.0
**Status:** ✅ COMPLETE & READY TO USE

