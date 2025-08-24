package seleniumpackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertEaxmple {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		Thread.sleep(5000);
		driver.findElement(By.id("alertButton")).click();
		Thread.sleep(10000);
		// accept the alert
		driver.switchTo().alert().accept();
		
		//dismiss the alert
		//driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[text()='Click me'][@id='confirmButton']")).click();
		Thread.sleep(5000);
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(5000);
		driver.switchTo().alert().dismiss();
		
		
		
		

	}

}
