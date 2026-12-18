package tests;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationSteps {
    private WebDriver driver;

    @Given("I open the registration page")
    public void openPage() {
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.getBoolean("headless");
        if (browser.equals("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) options.addArguments("-headless");
            driver = new FirefoxDriver(options);
        } else if (browser.equals("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new");
            driver = new ChromeDriver(options);
        } else {
            throw new IllegalArgumentException("Unknown browser: " + browser);
        }
        driver.manage().window().setSize(new Dimension(1280, 1000));
        // Open the original local HTML file, without a web server.
        String pageUrl = Path.of("site", "Register.html").toAbsolutePath().toUri().toString();
        driver.get(pageUrl);
    }

    @When("I fill in valid registration details")
    public void fillForm() {
        type("dp", "01/01/1990");
        type("member_firstname", "Anna");
        type("member_lastname", "Smith");
        type("member_emailaddress", "anna@example.com");
        type("member_confirmemailaddress", "anna@example.com");
        type("signupunlicenced_password", "Test123!");
        type("signupunlicenced_confirmpassword", "Test123!");
        clickCheckbox("signup_basketballrole_19");
        clickCheckbox("sign_up_25");
        clickCheckbox("sign_up_26");
        clickCheckbox("fanmembersignup_agreetocodeofethicsandconduct");
    }

    @When("I change the registration details to {string}")
    public void changeDetails(String problem) {
        switch (problem) {
            case "missing surname": type("member_lastname", ""); break;
            case "different passwords": type("signupunlicenced_confirmpassword", "Other123!"); break;
            case "terms not accepted": clickCheckbox("sign_up_25"); break;
            default: throw new IllegalArgumentException(problem);
        }
    }

    @When("I submit the registration form")
    public void submit() {
        waitForElement(By.name("join")).click();
    }

    @Then("I should see the account confirmation")
    public void verifySuccess() {
        WebElement heading = waitForElement(By.xpath("//h2[contains(., 'THANK YOU FOR CREATING AN ACCOUNT')]"));
        assertEquals("THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND", heading.getText());
        assertTrue(driver.getCurrentUrl().endsWith("/Success.html"));
    }

    @Then("I should see the error for {string} with text {string}")
    public void verifyError(String field, String message) {
        By locator = By.cssSelector("[data-valmsg-for='" + field + "'].field-validation-error");
        assertEquals(message, waitForElement(locator).getText());
        assertTrue(driver.getCurrentUrl().endsWith("/Register.html"));
    }

    // Explicit wait (VG): wait until an element is visible.
    private WebElement waitForElement(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void type(String id, String text) {
        WebElement input = waitForElement(By.id(id));
        input.clear();
        if (!text.isEmpty()) input.sendKeys(text);
    }

    private void clickCheckbox(String id) {
        // Without the external CSS, the checkbox itself may be visible.
        WebElement checkbox = driver.findElement(By.id(id));
        if (checkbox.isDisplayed()) {
            checkbox.click();
        } else {
            // With the original CSS, click the styled checkbox instead.
            waitForElement(By.cssSelector("label[for='" + id + "'] .box")).click();
        }
    }

    @After
    public void closeBrowser() {
        if (driver != null) driver.quit();
    }
}
