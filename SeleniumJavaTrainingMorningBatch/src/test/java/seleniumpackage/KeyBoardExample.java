package seleniumpackage;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardExample {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//driver.get("https://www.google.com/");		
		//driver.findElement(By.name("q")).sendKeys("ABCD"+Keys.ENTER);
		
		driver.get("https://demo.nopcommerce.com/");		
		Actions actionProvider=new Actions(driver);
		Action keydown=actionProvider.keyDown(Keys.CONTROL).sendKeys("a").build();
		keydown.perform();
		
		
		

	}

}
