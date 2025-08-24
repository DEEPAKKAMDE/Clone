package seleniumpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitAndExplicitWaitExample {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/login/");
		driver.findElement(By.id("email")).sendKeys("test@gamil.com");
		driver.findElement(By.id("pass")).sendKeys("Abcde890");
		// Create WebDriverWait Reference
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement loginButton = (WebElement) wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginnnbutton")));

		//Thread.sleep(30000);
		//loginButton.click();
		//driver.findElement(By.id("logintest")).click();

	}

}
