package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CoursePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    // Task #2 & #11 Locators
    private final By firstCourseCard = By.xpath("/html/body/div[2]/main/div/section/div[1]");
    private final By aboutSection = By.cssSelector("section[id='overview']");
    private final By aboutHeader = By.xpath("//section[@id='overview']//h3");

    // Task #11 Specific Card Elements
    private final By cardImage = By.cssSelector("img[alt*='تحليل']");
    private final By cardTitle = By.cssSelector("h3.text-primary-blue-900");
    private final By instructorName = By.cssSelector("h6.text-secondary");
    private final By subscribeBtn = By.xpath("//button[contains(text(),'اشترك الآن')]");

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void clickFirstCourse() {
        // Capture the URL before clicking
        String previousUrl = driver.getCurrentUrl();

        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(firstCourseCard));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", card);
        card.click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(previousUrl)));
        wait.until(d -> js.executeScript("return document.readyState").equals("complete"));
    }

    public boolean isAboutSectionDisplayed() {
        try {
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(aboutSection));
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", section);
            wait.until(ExpectedConditions.visibilityOfElementLocated(aboutHeader));

            return section.isDisplayed();
        } catch (Exception e) {
            System.out.println("Wait failed. Current URL: " + driver.getCurrentUrl());
            return false;
        }
    }

    // Task #11: Validation logic
    public boolean verifyCourseCardUI() {
        WebElement card = driver.findElement(firstCourseCard);
        boolean hasImg = card.findElement(cardImage).isDisplayed();
        boolean hasTitle = card.findElement(cardTitle).isDisplayed();
        boolean hasInstructor = card.findElement(instructorName).isDisplayed();
        boolean hasBtn = card.findElement(subscribeBtn).isDisplayed();

        return hasImg && hasTitle && hasInstructor && hasBtn;
    }
}