package arrayexample;

//public class SynchronizationDemo {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub

	//}

//}
//package demopack;
//
//public class SynchronizationDemo {
//
//}

//package demopack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationDemo {

  public static void main(String[] args) {

      WebDriver driver = new ChromeDriver();

      driver.manage().window().maximize();

      driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

      // ===============================
      // Implicit Wait
      // ===============================

      driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

      // ===============================
      // Explicit Wait
      // ===============================

      WebDriverWait explicitWait =
              new WebDriverWait(driver, Duration.ofSeconds(100));

      // ===============================
      // Fluent Wait
      // ===============================

      FluentWait<WebDriver> fluentWait =
              new FluentWait<>(driver)
              .withTimeout(Duration.ofSeconds(20))
              .pollingEvery(Duration.ofSeconds(2))
              .ignoring(NoSuchElementException.class);

      // Click Start Button
      driver.findElement(By.xpath("//button")).click();

      // Wait Until Hello World Appears
      WebElement message = explicitWait.until(
              ExpectedConditions.visibilityOfElementLocated(
                      By.id("finish")));

      System.out.println(message.getText());

      driver.quit();
  }
}