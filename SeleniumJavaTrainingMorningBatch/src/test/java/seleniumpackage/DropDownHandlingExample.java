package seleniumpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandlingExample {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();

		// 1st Way
		List<WebElement> birthMonth = driver.findElements(By.xpath("//select[@id='month']/option"));
		// System.out.println("Total Dropdown Values = "+birthMonth.size());
		birthMonth.get(1).click();
		/*
		 * System.out.println(birthMonth.get(0).isEnabled());
		 * System.out.println(birthMonth.get(0).isDisplayed());
		 * System.out.println(birthMonth.get(0).isSelected());
		 */

		// 2nd Way
		WebElement bm = driver.findElement(By.xpath("//select[@id='month']"));
		// Will Use Select Class
		Select month = new Select(bm); // Parameterized Constructor
		// Select by Visible Text
		month.selectByVisibleText("Jun");
		// Select by Value
		month.selectByValue("9");

		// Select by Index
		month.selectByIndex(10);

		// Get Current Selected Value from DropDown
		System.out.println(month.getFirstSelectedOption().getText());

		// 3rd Way
		List<WebElement> dropdown = month.getOptions();
		System.out.println("Total Dropdown Values are " + dropdown.size());
		String ExpectedResult = "Mar";
		for (int i = 0; i < dropdown.size(); i++) {
			if (dropdown.get(i).getText().equalsIgnoreCase(ExpectedResult)) {
				dropdown.get(i).click();
				System.out.println(ExpectedResult + "Selected");
				break;
			}
		}

		// 4th Way

		bm.sendKeys("Dec");

		// 5th Way
		Thread.sleep(3000);
		driver.findElement(By.xpath("//select[@id='month']")).sendKeys("Apr");

		// Checking if Dropdown is support Multiple Selection or Not.

		System.out.println(month.isMultiple());// false

	}

}
