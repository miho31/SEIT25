package io.cucumber.glue;

import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.pages.Home;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExpectedLinks extends Context{
    Home homePage;

    public ExpectedLinks(Manager manager) {
        super(manager);
        this.homePage = new Home(getDriver());
    }

    @Then("User can validate availability of expected links")
    public void user_can_validate_availability_of_expected_links() {
        List<String> expectedList = Arrays.asList(
                "A/B Testing",
                "Add/Remove Elements",
                "Basic Auth (user and pass: admin)",
                "Broken Images",
                "Challenging DOM",
                "Context Menu",
                "Digest Authentication (user and pass: admin)",
                "Disappearing Elements",
                "Drag and Drop",
                "Dropdown",
                "Dynamic Content",
                "Dynamic Controls",
                "Dynamic Loading",
                "Entry Ad",
                "Exit Intent",
                "File Download",
                "File Upload",
                "Floating Menu",
                "Forgot Password",
                "Form Authentication",
                "Geolocation",
                "Horizontal Slider",
                "Infinite Scroll",
                "Inputs",
                "JavaScript Alerts",
                "JavaScript onload event error",
                "Key Presses",
                "Large & Deep DOM",
                "Multiple Windows",
                "Nested Frames",
                "Notification Messages",
                "Redirect Link",
                "Secure File Download",
                "Shadow DOM",
                "Shifting Content",
                "Slow Resources",
                "Sortable Data Tables",
                "Status Codes",
                "Typos",
                "WYSIWYG Editor"
        );
        List<String> actualList = homePage.actualList();
        for (String link : expectedList){
            assertTrue(
                    actualList.contains(link),
                    "FAILED: Expected link is missing: " + link
            );

            System.out.println("PASSED: " + link + " is displayed");
        }
    }
}
