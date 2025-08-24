package seleniumpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class RadioButtonHandling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();
		// 1st Way to Handle Radio Button
		/*
		 * driver.findElement(By.xpath("//input[@value='1']")).click();
		 * driver.findElement(By.xpath("//input[@value='2']")).click();
		 * driver.findElement(By.xpath("//input[@value='-1']")).click();
		 */

		// 2nd Way to handle Radio Button
		List<WebElement> radio = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total Radio Buttons =" + radio.size());
		System.out.println(radio.get(0).isEnabled());
		System.out.println(radio.get(1).isDisplayed());
		System.out.println(radio.get(2).isSelected());
		Thread.sleep(3000);

		// 3rd Way
		List<WebElement>radio1=driver.findElements(By.xpath("//label[contains(@class,'mt')]"));
		String ExpectedResult = "Custom";
		for (int i = 0; i < radio1.size(); i++) {

			if (radio1.get(i).getText().equalsIgnoreCase(ExpectedResult)) {
				radio1.get(i).click();
				System.out.println(ExpectedResult + "Clicked");
				break;
			}

		}

	}

}
