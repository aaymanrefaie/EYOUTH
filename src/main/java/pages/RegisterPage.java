//package pages;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.*;
//import java.time.Duration;
//
//public class RegisterPage {
//    WebDriver driver;
//    WebDriverWait wait;
//
//    public RegisterPage(WebDriver driver) {
//        this.driver = driver;
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    }
//
//    By username = By.name("username");
//    By email = By.name("email");
//    By password = By.name("password");
//    By submitBtn = By.xpath("//button[@type='submit']");
//    By errorMsg = By.xpath("//*[contains(text(),'اسم المستخدم')]");
//
//    public void registerWithoutUsername(String emailVal, String passVal) {
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailVal);
//        driver.findElement(password).sendKeys(passVal);
//
//        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
//    }
//    public boolean isErrorDisplayed() {
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).isDisplayed();
//    }
//}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class RegisterPage {

    WebDriver driver;
    WebDriverWait wait;

    // ── Locators
    By username  = By.name("username");
    By email     = By.name("email");
    By password  = By.name("password");
    By submitBtn = By.xpath("//button[@type='submit']");

    // ── Try multiple selectors for the error message
    // ── One of these should match what the site actually shows
    private final By[] errorSelectors = {
            By.xpath("//*[contains(text(),'اسم المستخدم')]"),   // contains username in Arabic
            By.xpath("//*[contains(text(),'مطلوب')]"),           // contains "required" in Arabic
            By.xpath("//*[contains(text(),'required')]"),         // English "required"
            By.cssSelector(".error"),                             // common error class
            By.cssSelector(".invalid-feedback"),                  // Bootstrap validation class
            By.cssSelector("[class*='error']"),                   // any class containing "error"
            By.cssSelector("span.help-block"),                    // another common pattern
    };

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void registerWithoutUsername(String emailVal, String passVal) {
        // Fill email
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailVal);

        // Fill password
        driver.findElement(password).sendKeys(passVal);

        // Leave username EMPTY — do not touch it

        // Click submit
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();

        System.out.println("✅ Form submitted without username");
    }

    public boolean isErrorDisplayed() {
        // Try each error selector
        for (By selector : errorSelectors) {
            try {
                List<WebElement> elements = driver.findElements(selector);
                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                    System.out.println("✅ Error found with selector: " + selector);
                    System.out.println("   Error text: " + elements.get(0).getText());
                    return true;
                }
            } catch (Exception ignored) {}
        }

        // Nothing found — print page source snippet to help debug
        System.out.println("❌ No error message found with any selector!");
        System.out.println("   Current URL: " + driver.getCurrentUrl());
        System.out.println("   Tip: open the signup page manually, submit without username,");
        System.out.println("        then inspect the red error text and paste its selector here.");
        return false;
    }
}