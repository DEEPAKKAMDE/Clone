package seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(5000);
		driver.findElement(By.id("email")).sendKeys("test@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("1234567890");
		driver.findElement(By.id("loginbutton")).click();

		// driver.findElement(By.name("email")).sendKeys("demo@gmail.com");
		// driver.findElement(By.name("pass")).sendKeys("Test@1234#");

//		System.out.println("Before Click "+driver.getTitle());
		// driver.findElement(By.linkText("Sign up for Facebook01")).click();
		// driver.findElement(By.partialLinkText("Sign up 123")).click();
//		System.out.println("After Click "+driver.getTitle());

//		driver.findElement(By.name("email")).sendKeys("demo@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.id("email")).clear();

	}

}
