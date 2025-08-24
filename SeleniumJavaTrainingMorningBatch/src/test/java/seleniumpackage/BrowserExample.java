package seleniumpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserExample {

	public static void main(String[] args) {
	
		// This Statment is used to open the Chrome Browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		// This Statement is used to open the FireFox Browser
		//WebDriver driver=new FirefoxDriver();
		
		//WebDriver driver=new EdgeDriver();
		driver.get("https://www.selenium.dev/");
		}

}
