package seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorExample {

	public static void main(String[] args) {

		// Press CTRL + SHIFT + O ( to import the libraries )
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		// tag id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mobile");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Mobile");
		
		// tag class
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Testing");
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Testing");
		
		// tag attribute
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Software");
		//driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("Software");
		
		
		
		// tag class attribute
		//driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("Laptop");
		//driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("Laptop");
		
		

	}
}
