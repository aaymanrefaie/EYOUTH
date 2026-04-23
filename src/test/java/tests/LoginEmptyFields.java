package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;

public class LoginEmptyFields extends BaseTest {
    @Test
    public void testLoginEmptyFields() {
        // We use the 'driver' inherited from BaseTest
        LoginPage login = new LoginPage(driver);
        SoftAssert softAssert = new SoftAssert();

        login.login("", "");

        softAssert.assertEquals(login.getEmailErrorMessage(), "مطلوب",
                "Email field validation message mismatch!");

        softAssert.assertEquals(login.getPasswordErrorMessage(), "مطلوب",
                "Password field validation message mismatch!");
        softAssert.assertAll();
    }
}
