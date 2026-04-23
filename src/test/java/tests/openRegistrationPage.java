package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class openRegistrationPage extends BaseTest {
    @Test
    public void testJoinUsNavigation() {
        HomePage homePage = new HomePage(driver);
        homePage.clickJoinUs();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}