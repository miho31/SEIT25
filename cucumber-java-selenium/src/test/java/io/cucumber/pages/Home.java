package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class Home {
  By sdtLink = By.linkText("Sortable Data Tables");
  By basicAuthLink = By.linkText("Basic Auth");
  By allLinks = By.cssSelector("#content ul li");

  ChromeDriver driver;

  public Home(ChromeDriver driver) {
    this.driver = driver;
  }

  public void clickSortableDataTablesLink() {
    driver.findElement(sdtLink).click();
  }

  public void clickBasicAuthLink() {
    driver.findElement(basicAuthLink).click();
  }

  public List<String> actualList() {
    List<WebElement> linksFound = driver.findElements(allLinks);
    List<String> retrievedList = new ArrayList<>();
    for (WebElement link : linksFound){
      retrievedList.add(link.getText().trim());
    }
    return retrievedList;
  }
}
