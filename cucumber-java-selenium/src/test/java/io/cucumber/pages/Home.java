package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Home {
  By sdtLink = By.linkText("Sortable Data Tables");
  By basicAuthLink = By.linkText("Basic Auth");
  By allLinks = By.cssSelector("#content ul li");

  ChromeDriver driver;
  WebDriverWait wait;

  public Home(ChromeDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

  }

  public void clickSortableDataTablesLink() {
    driver.findElement(sdtLink).click();
  }

  public void clickBasicAuthLink() {
    driver.findElement(basicAuthLink).click();
  }

  public List<String> actualList() {
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allLinks));
    List<WebElement> linksFound = driver.findElements(allLinks);
    List<String> retrievedList = new ArrayList<>();
    for (WebElement link : linksFound){
      retrievedList.add(link.getText().trim());
    }
    return retrievedList;
  }
}
