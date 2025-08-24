package seleniumpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickedExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("file:///C:/Users/HP/Desktop/example11.html");
		WebElement button = driver.findElement(By.id("dblClickBtn"));
		
		
		Actions actions=new Actions(driver);	
		actions.doubleClick(button);
		actions.build().perform();
		System.out.println("Double Clicked Successfully.....");
		

	}

}
