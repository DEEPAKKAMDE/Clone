package seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextExample {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		// driver.manage().window().minimize();
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(5000);
		//System.out.println("Login Button Text is = "+driver.findElement(By.id("loginbutton")).getText());
		WebElement button=driver.findElement(By.id("loginbutton"));
		String buttonTxt=button.getText();
		System.out.println("Login Button Text is ="+buttonTxt);
	}

}
