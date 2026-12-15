package project.automation.pages;

import org.openqa.selenium.By;
import project.automation.elements.Element;

/**
 * The list of books in one category
 */
public class CategoryPage {
    public static final Element HEADER = new Element("Category header", By.cssSelector(".page-header h1"));
    public static final Element THE_VACATIONERS_BOOK = new Element("\"The Vacationers\" book", By.cssSelector("h3 a[title=\"The Vacationers\"]"));
}
