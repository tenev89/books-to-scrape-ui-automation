package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.SideBar;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "Successfully loading the home page")
public class SuccessfulLoadingOfHomePageTest extends BaseTest {
    public void loadHomePage() {
        HomePage.open();
        HomePage.verifyPageTitle("All products | Books to Scrape - Sandbox",
                "Home page did not load: the page title is not as expected");
        SideBar.verifyBooksBreadcrumbText("Books",
                "Home page did not load: the 'Books' breadcrumb is missing");
    }
}
