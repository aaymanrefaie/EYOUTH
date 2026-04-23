package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class FooterTest extends BaseTest {
    @BeforeMethod
    public void resetState() {
        driver.get("https://eyouthlearning.com/ar");
    }

    @Test(priority = 1)
    public void testFacebookLink() {
        HomePage homePage = new HomePage(driver);
        homePage.scrollToFooter();
        homePage.clickFacebook();
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook.com"),
                "Facebook URL assertion failed!");
    }

    @Test(priority = 2)
    public void testLinkedInLink() {
        HomePage homePage = new HomePage(driver);
        homePage.scrollToFooter();
        homePage.clickLinkedIn();
        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin.com"),
                "LinkedIn URL assertion failed!");
    }

    @Test(priority = 3)
    public void testYoutubeLink() {
        HomePage homePage = new HomePage(driver);
        homePage.scrollToFooter();
        homePage.clickYoutubeAndSwitch();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("youtube.com"),
                "The YouTube tab did not open correctly. Current URL: " + currentUrl);

        String originalWindow = driver.getWindowHandle();
        driver.close();
        driver.switchTo().window(originalWindow);
    }
}
