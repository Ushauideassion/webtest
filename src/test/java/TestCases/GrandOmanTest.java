package TestCases;

import Base.BaseTest;
import Pages.GrandOmanPage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class GrandOmanTest extends BaseTest {

    @Test(priority = 1)
    public void testAboutUsNavigation() {
        GrandOmanPage page = new GrandOmanPage(driver);
        page.goToAboutUs();
        Assert.assertTrue(page.getCurrentPageURL().contains("about-us"));
        Reporter.log("✅ Navigated to About Us page", true);
    }

    @Test(priority = 2)
    public void testBusinessVerticalsNavigation() {
        GrandOmanPage page = new GrandOmanPage(driver);
        page.goToBusinessVerticals();
        Assert.assertTrue(page.getCurrentPageURL().contains("business-verticals"));
        Reporter.log("✅ Navigated to Business Verticals page", true);
    }

    @Test(priority = 3)
    public void testGroupEntitiesNavigation() {
        GrandOmanPage page = new GrandOmanPage(driver);
        page.goToGroupEntities();
        Assert.assertTrue(page.getCurrentPageURL().contains("group-entities"));
        Reporter.log("✅ Navigated to Group Entities page", true);
    }

    @Test(priority = 4)
    public void testCareersNavigation() {
        GrandOmanPage page = new GrandOmanPage(driver);
        page.goToCareers();
        Assert.assertTrue(page.getCurrentPageURL().contains("careers"));
        Reporter.log("✅ Navigated to Careers page", true);
    }

    @Test(priority = 5)
    public void testContactUsNavigation() {
        GrandOmanPage page = new GrandOmanPage(driver);
        page.goToContactUs();
        Assert.assertTrue(page.getCurrentPageURL().contains("contact-us"));
        Reporter.log("✅ Navigated to Contact Us page", true);
    }
}
