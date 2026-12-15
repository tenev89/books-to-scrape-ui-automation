package project.automation.elements;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A table with one field per row: the name in the "th" cell and the value in the "td" cell
 */
public class Table extends Element {

    public Table(String name, By locator) {
        super(name, locator);
    }

    /**
     * Reads the whole table
     *
     * @return every field name with its value, e.g. "UPC" -> "6957f44c3847a760"
     */
    public Map<String, String> getRows() {
        Map<String, String> rows = new LinkedHashMap<>();
        for (WebElement row : find().findElements(By.tagName("tr"))) {
            String field = row.findElement(By.tagName("th")).getText();
            String value = row.findElement(By.tagName("td")).getText();
            rows.put(field, value);
        }
        return rows;
    }

    /**
     * Asserts that the table has exactly the expected fields and values
     */
    @Step("Verify the rows of {this.name}")
    public void verifyRows(Map<String, String> expectedRows) {
        Assert.assertEquals(getRows(), expectedRows, name + " has the wrong rows");
    }
}
