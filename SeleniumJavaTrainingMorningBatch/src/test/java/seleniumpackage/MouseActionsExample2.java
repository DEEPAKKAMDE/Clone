package seleniumpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsExample2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
		WebElement boxA=driver.findElement(By.xpath("//li[text()='A']"));
		WebElement boxD=driver.findElement(By.xpath("//li[text()='D']"));
		
		Actions actions=new Actions(driver);
		//actions.contextClick(boxD);
		//actions.contextClick(boxA);
		actions.doubleClick(boxD);
		actions.build().perform();
		System.out.println("Testing.....");
		Thread.sleep(4000);
		

	}

}
