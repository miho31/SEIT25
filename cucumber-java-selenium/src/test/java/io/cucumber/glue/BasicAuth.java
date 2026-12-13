package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.BasicAuthPage;
import io.cucumber.pages.Home;
import org.openqa.selenium.support.ui.WebDriverWait;



import java.time.Duration;


public class BasicAuth extends Context {
    Home homePage;
    BasicAuthPage basicAuthPage;
    WebDriverWait wait;

    public BasicAuth(Manager manager) {
        super(manager);
        this.homePage = new Home(getDriver());
        this.basicAuthPage = new BasicAuthPage(getDriver());
        this.wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
    }

    @Given("User is in Homepage of {string}")
    public void user_is_in_homepage_of(String string) {
        getDriver().get("https://the-internet.herokuapp.com/");
    }

    @When("User clicks on Link Text {string}")
    public void user_clicks_on_link_text(String string) {
        homePage.clickBasicAuthLink();
    }

    @And("username and password are supplemented through the URL")
    public void username_and_password_are_supplemented_through_the_url() throws InterruptedException {
        // username and password are supplemented through URL
        getDriver().get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }

    @Then("User will be redirected to the congratulatory message page")
    public void user_will_be_redirected_to_the_congratulatory_message_page() throws InterruptedException {
        String expectedMessage = "Congratulations! You must have the proper credentials.";
        if (basicAuthPage.successMsg().equalsIgnoreCase(expectedMessage)) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }
    }
}
