package seleniumpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathExample {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		/*driver.get("https://www.facebook.com/login/");
		driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']"))
		.sendKeys("testing@gmail.com");*/
		
		
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		driver.findElement(By.xpath("//input[@type='text'][@name='firstname']"))
		.sendKeys("Deepak");
		

	}

}
