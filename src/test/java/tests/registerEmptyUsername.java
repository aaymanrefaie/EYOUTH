package tests;

import base.BaseTest;
import pages.HomePage;
import pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class registerEmptyUsername extends BaseTest {

    @Test
    public void testRegisterWithEmptyUsername() {

        // Step 1: Go to home and click Join Us → navigates to /signup
        HomePage home = new HomePage(driver);
        home.clickJoinUs();

        // Debug: confirm we are on the signup page
        System.out.println("✅ Current URL after clickJoinUs: " + driver.getCurrentUrl());

        // Step 2: Fill email + password but leave username empty, then submit
        RegisterPage reg = new RegisterPage(driver);
        reg.registerWithoutUsername("test@test.com", "123456");

        // Debug: confirm we are still on signup (not redirected away)
        System.out.println("✅ Current URL after submit: " + driver.getCurrentUrl());

        // Step 3: Assert the username error message appears
        Assert.assertTrue(
                reg.isErrorDisplayed(),
                "FAILED: Error message 'اسم المستخدم' was not displayed after submitting without username"
        );

        System.out.println("✅ TC-04 PASSED: Username error message displayed correctly");
    }
}