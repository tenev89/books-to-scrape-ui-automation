package project.automation.pages;

import org.openqa.selenium.By;
import project.automation.elements.Element;
import project.automation.elements.Table;

/**
 * The page of a single book, the same for every book
 */
public class BookPage {
    public static final Element TITLE = new Element("Book title", By.cssSelector(".product_main h1"));
    public static final Element PRICE = new Element("Book price", By.cssSelector(".product_main .price_color"));
    public static final Table PRODUCT_INFORMATION = new Table("Product information table", By.cssSelector("table"));
}
