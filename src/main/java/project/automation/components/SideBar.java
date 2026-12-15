package project.automation.components;

import org.openqa.selenium.By;
import project.automation.elements.Element;

/**
 * The category list on the left side of the page
 */
public class SideBar {
    public static final Element BOOKS_CATEGORY = category("Books");
    public static final Element TRAVEL_CATEGORY = category("Travel");
    public static final Element FICTION_CATEGORY = category("Fiction");

    private static Element category(String categoryName) {
        return new Element("\"" + categoryName + "\" category",
                By.xpath("//div[@class='side_categories']//a[normalize-space(text())='" + categoryName + "']"));
    }
}
