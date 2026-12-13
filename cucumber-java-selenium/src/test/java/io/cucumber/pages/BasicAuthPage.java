package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasicAuthPage {
    By congratsMsg = By.xpath("//div/p");

    WebDriver driver;
    WebDriverWait wait;


    public BasicAuthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String successMsg(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(congratsMsg)).getText();
    }

}
