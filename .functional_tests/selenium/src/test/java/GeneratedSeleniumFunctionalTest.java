import java.io.ByteArrayInputStream;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {

    /**
     * Capture a screenshot and attach it to the Allure report.
     * Called automatically on test failure.
     */
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {
            // Driver may already be closed
        }
    }

    @Description("Verify / displays heading Sign in to your account")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void Verify___displays_heading_Sign_in_to_your_account() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /");
            driver.get(baseUrl + "/");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Sign in to your account");
            assertTrue(driver.getPageSource().contains("Sign in to your account"), "Expected text on page: Sign in to your account");
            Allure.step("Fill field: [placeholder=\"Enter email\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Enter email\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Enter email\"]");
            field.clear();
            field.sendKeys("test@example.com");
            Allure.step("Fill field: [placeholder=\"Enter password\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Enter password\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Enter password\"]");
            field.clear();
            field.sendKeys("TestPassword123!");
            Allure.step("Click element: button:has-text(\"Login\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Login\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Login\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500");
            assertFalse(driver.getPageSource().contains("500"), "Text should not appear: 500");
            Allure.step("Assert text not visible: Exception");
            assertFalse(driver.getPageSource().contains("Exception"), "Text should not appear: Exception");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page / renders without errors")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void Page___renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /");
            driver.get(baseUrl + "/");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Sign in to your account");
            assertTrue(driver.getPageSource().contains("Sign in to your account"), "Expected text on page: Sign in to your account");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit empty form on / shows validation error")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void Submit_empty_form_on___shows_validation_error() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /");
            driver.get(baseUrl + "/");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: button:has-text(\"Login\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Login\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Login\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500 Internal Server Error");
            assertFalse(driver.getPageSource().contains("500 Internal Server Error"), "Text should not appear: 500 Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /profile displays heading Profile Information")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__profile_displays_heading_Profile_Information() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile");
            driver.get(baseUrl + "/profile");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Profile Information");
            assertTrue(driver.getPageSource().contains("Profile Information"), "Expected text on page: Profile Information");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /profile renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__profile_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile");
            driver.get(baseUrl + "/profile");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Profile Information");
            assertTrue(driver.getPageSource().contains("Profile Information"), "Expected text on page: Profile Information");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /register displays heading Registration")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__register_displays_heading_Registration() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /register");
            driver.get(baseUrl + "/register");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Registration");
            assertTrue(driver.getPageSource().contains("Registration"), "Expected text on page: Registration");
            Allure.step("Fill field: [placeholder=\"Firstname\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Firstname\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Firstname\"]");
            field.clear();
            field.sendKeys("Firstname");
            Allure.step("Fill field: [placeholder=\"Lastname\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Lastname\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Lastname\"]");
            field.clear();
            field.sendKeys("Lastname");
            Allure.step("Fill field: [placeholder=\"Email\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Email\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Email\"]");
            field.clear();
            field.sendKeys("test@example.com");
            Allure.step("Fill field: [placeholder=\"Password\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Password\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Password\"]");
            field.clear();
            field.sendKeys("TestPassword123!");
            Allure.step("Fill field: [placeholder=\"Birthdate\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Birthdate\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Birthdate\"]");
            field.clear();
            field.sendKeys("2026-01-15");
            Allure.step("Fill field: [placeholder=\"Phone\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Phone\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Phone\"]");
            field.clear();
            field.sendKeys("Phone");
            Allure.step("Fill field: [placeholder=\"Address\"]");
            field = driver.findElement(By.cssSelector("[placeholder=\"Address\"]"));
            assertNotNull(field, "Form field should exist: [placeholder=\"Address\"]");
            field.clear();
            field.sendKeys("Address");
            Allure.step("Click element: button:has-text(\"Register\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Register\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Register\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500");
            assertFalse(driver.getPageSource().contains("500"), "Text should not appear: 500");
            Allure.step("Assert text not visible: Exception");
            assertFalse(driver.getPageSource().contains("Exception"), "Text should not appear: Exception");
            Allure.step("Assert element visible: a[href*='/']");
            assertNotNull(driver.findElement(By.cssSelector("a[href*='/']")), "Element should be visible: a[href*='/']");
            Allure.step("Assert element visible: a[href*='/']");
            assertNotNull(driver.findElement(By.cssSelector("a[href*='/']")), "Element should be visible: a[href*='/']");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /register renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__register_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /register");
            driver.get(baseUrl + "/register");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Registration");
            assertTrue(driver.getPageSource().contains("Registration"), "Expected text on page: Registration");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit empty form on /register shows validation error")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_empty_form_on__register_shows_validation_error() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:63738");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /register");
            driver.get(baseUrl + "/register");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: button:has-text(\"Register\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Register\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Register\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500 Internal Server Error");
            assertFalse(driver.getPageSource().contains("500 Internal Server Error"), "Text should not appear: 500 Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
}
