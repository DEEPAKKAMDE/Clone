package seleniumpackage;

import java.time.Duration;
import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.NoSuchElementException;

public class FluentWaitExample {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open dynamic loading example (Example 1: Hidden Element)
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

		// Click Start button
		driver.findElement(By.xpath("//div[@id='start']/button")).click();

		// Define FluentWait
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20)) // max wait 20s
				.pollingEvery(Duration.ofSeconds(2)) // check every 2s
				.ignoring(NoSuchElementException.class);

		// Wait until "Hello World!" text appears
		WebElement helloText = wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				WebElement element = driver.findElement(By.xpath("//h4[text()='Hello World!']"));
				if (element.isDisplayed()) {
					return element;
				} else {
					return null;
				}
			}
		});

		// Print the loaded text
		System.out.println("Text Found: " + helloText.getText());

		// driver.quit();
	}
}
