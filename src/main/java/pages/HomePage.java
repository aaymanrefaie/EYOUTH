package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    private final By searchField = By.xpath("//div[@class='relative max-w-[510px] grow']//input");
    private final By searchSuggestion = By.xpath("//span[contains(.,'How to Join a Bank? / كيف تنضم إلى البنك؟')]");
    private final By allCoursesLink = By.xpath("//a[contains(@href, '/courses')]");
    private final By joinUsBtn = By.xpath("//a[contains(text(),'أنضم')]");

    private final By facebookIcon = By.xpath("//a[contains(@href, 'facebook.com')]");
    private final By linkedinIcon = By.xpath("//a[contains(@href, 'linkedin.com')]");
    private final By youtubeIcon = By.xpath("//a[contains(@href, 'youtube.com')]");


    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(90));
        this.js = (JavascriptExecutor) driver;
    }
    // Searching for كيف تنضم إلى البنك
    public void searchForKeyword(String keyword) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchField));
        input.click();
        input.clear();
        input.sendKeys(keyword);
        try {
            WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestion));
            js.executeScript("arguments[0].click();", suggestion);

        } catch (Exception e) {
            // Fallback if the suggestion doesn't appear
            System.out.println("Suggestion did not appear, trying fallback...");
            By fallback = By.xpath("//a[contains(.,'Mohamed El Asal')]");
            wait.until(ExpectedConditions.elementToBeClickable(fallback)).click();
        }

        wait.until(ExpectedConditions.urlContains("courses"));
    }

    public void clickAllCourses() {
        String oldUrl = driver.getCurrentUrl();
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(allCoursesLink));

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
        js.executeScript("arguments[0].click();", el);

        // FORCE the test to wait until the URL is no longer the Home Page URL
        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));
            System.out.println("Navigation successful! New URL: " + driver.getCurrentUrl());
        } catch (TimeoutException e) {
            throw new RuntimeException("Click was performed but the URL never changed. The button might be inactive.");
        }
    }

    public void clickJoinUs() {
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(joinUsBtn));

        js.executeScript("arguments[0].removeAttribute('target');", el);

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);

        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        js.executeScript("arguments[0].click();", el);
        By emailField = By.name("email");
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    public void scrollToFooter() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    public void clickFacebook() {
        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(facebookIcon));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", icon);
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        icon.click();
        switchToNewestTab();
    }

    public void clickLinkedIn() {
        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(linkedinIcon));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", icon);
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        icon.click();
        switchToNewestTab();
    }

    public void clickYoutubeAndSwitch() {
        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(youtubeIcon));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", icon);
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        icon.click();
        switchToNewestTab();
    }

    private void switchToNewestTab() {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
        wait.until(d -> !d.getCurrentUrl().contains("eyouthlearning"));
    }
}