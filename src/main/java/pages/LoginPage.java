package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By emailField = By.id("email");
    private final By passwordField = By.id("password");
    private final By loginBtn = By.xpath("//button[@type='submit']");

    private final By errorMsg = By.xpath("//p[text()='لم يتم العثور على حساب نشط للبيانات المقدمة']");

    private final By emailErrorMessage = By.xpath("//p[text()='البريد الإلكتروني مطلوب']");
    private final By passwordErrorMessage = By.xpath("//p[text()='كلمة المرور مطلوبة']");// General error class

    private final By generalErrorMsg = By.xpath("//p[contains(text(),'حساب نشط')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String email, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }

    public String getEmailErrorMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailErrorMessage));
        return driver.findElement(emailErrorMessage).getText();
    }

    public String getPasswordErrorMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorMessage));
        return driver.findElement(passwordErrorMessage).getText();
    }

    public String getGeneralErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(generalErrorMsg)).getText();
    }
}