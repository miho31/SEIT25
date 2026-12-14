package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.*;
import io.cucumber.pages.Home;
import io.cucumber.pages.SortablesTablesPage;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SortableTables extends Context{
    Home homePage;
    SortablesTablesPage sortableTablePage;
    WebDriverWait wait;


    public SortableTables (Manager manager) {
        super(manager);
        this.homePage = new Home(getDriver());
        this.sortableTablePage = new SortablesTablesPage(getDriver());
        this.wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
    }

    @When("User clicks on Sortable Data Tables link")
    public void user_clicks_on_sortable_data_tables_link() {
        homePage.clickSortableDataTablesLink();
    }

    @And("User got redirected to the sortable data tables page")
    public void user_got_redirected_to_the_sortable_data_tables_page() {
        sortableTablePage.actualTable();
    }

    @Then("User should be able to confirm first Table Example contents are correct")
    public void user_should_be_able_to_confirm_first_table_example_contents_are_correct() {
        List<List<String>> expectedTable = Arrays.asList(
                Arrays.asList("Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"),
                Arrays.asList("Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"),
                Arrays.asList("Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"),
                Arrays.asList("Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com")
        );

        List<List<String>> actualTable = sortableTablePage.actualTable();
            for (List<String> expectedRow : expectedTable) {
                assertTrue(
                        actualTable.contains(expectedRow),
                        "Expected row not found in the table: " + expectedRow
                );
        }
    }
}
