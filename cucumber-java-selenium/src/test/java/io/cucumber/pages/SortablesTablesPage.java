package io.cucumber.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SortablesTablesPage {
    By tbl1 = By.id("table1");
    By tableRows = By.cssSelector("#table1 tbody tr");
    By tableColumns = By.tagName("td");

    WebDriver driver;
    WebDriverWait wait;

    public SortablesTablesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    List<List<String>> actualTable = new ArrayList<>();

    public List<List<String>> actualTable() {
        WebElement table = driver.findElement(tbl1);
        List<WebElement> rows = table.findElements(tableRows);
        for (WebElement row : rows) {
            List<WebElement> columns = row.findElements(tableColumns);
            List<String> rowsData = new ArrayList<>();

            for (WebElement column : columns.subList(0, 5)) {
                rowsData.add(column.getText().trim());
            }
            actualTable.add(rowsData);
        }
        return actualTable;
    }
}
