package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CoursePage;
import pages.HomePage;

public class CourseDetailsTest extends BaseTest {

    @Test
    public void testCourseDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.clickAllCourses();

        CoursePage coursesPage = new CoursePage(driver);
        coursesPage.clickFirstCourse();

        Assert.assertTrue(coursesPage.isAboutSectionDisplayed(), "About section missing!");
    }
}
