package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CoursePage;

public class CourseCard extends BaseTest {
    @Test
    public void testCourseCardUI() {
        driver.get("https://eyouthlearning.com/ar/courses");
        CoursePage coursesPage = new CoursePage(driver);
        Assert.assertTrue(coursesPage.verifyCourseCardUI(), "Course card UI elements are missing!");
    }
}
