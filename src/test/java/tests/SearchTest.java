package tests;

import base.BaseTest;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {
    @Test
    public void testSearchWithValidKeyword() {
        HomePage homePage = new HomePage(driver);

        String keyword = "كيف تنضم إلى البنك";
        homePage.searchForKeyword(keyword);

        Assert.assertTrue(driver.getCurrentUrl().contains("courses"),
                "The URL did not navigate to the courses section after search.");
    }
}
