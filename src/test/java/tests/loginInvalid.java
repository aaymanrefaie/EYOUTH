package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class loginInvalid extends BaseTest {
    @Test(priority = 1)
    public void testInvalidLogin() {
        driver.get("https://eyouthlearning.com/ar/auth/login?redirect=/join-as-instructor");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong@email.com", "wrongpass");

        Assert.assertFalse(loginPage.getErrorMessage().isEmpty());
    }

    @Test(priority = 2)
    public void loginEmptyFields() {
        driver.get("https://eyouthlearning.com/ar/auth/login?redirect=/join-as-instructor");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        String emailError = loginPage.getEmailErrorMessage();
        String passwordError = loginPage.getPasswordErrorMessage();

        Assert.assertEquals(emailError, "البريد الإلكتروني مطلوب", "Email error message mismatch!");
        Assert.assertEquals(passwordError, "كلمة المرور مطلوبة", "Password error message mismatch!");
    }
}