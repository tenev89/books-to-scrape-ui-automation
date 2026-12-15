package project.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import project.automation.components.SideBar;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "Successfully loading the home page")
public class SuccessfulLoadingOfHomePageTest extends BaseTest {
    public void loadHomePage() {
        HomePage.open();
        Assert.assertEquals(HomePage.getPageTitle(), "All products | Books to Scrape - Sandbox",
                "Home page did not load: wrong page title");
        SideBar.BOOKS_CATEGORY.verifyText("Books");
    }
}
