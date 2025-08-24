package seleniumpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumScript {

	public static void main(String[] args) throws InterruptedException {

		/*
		 * Here, WebDriver is an Interface and ChromeDriver is a class.
		 */
		// This Satement is used to launch Chrome Browser
		WebDriver driver = new ChromeDriver();
	
		// This statement is used to maximize the browser
		driver.manage().window().maximize();
		// This Statement is used to open the URL
		driver.get("https://www.facebook.com/");
		// This Statement is used to get the Current URL
		System.out.println(driver.getCurrentUrl());
		// This Statement is used to get the WebPage/Page Title
		System.out.println(driver.getTitle());
		// This Statement is used to get the Page Source
		// System.out.println(driver.getPageSource());

		// This statement is used to wait for 2 sec
		Thread.sleep(2000);
		// This statement is used to minimize the browser
		// driver.manage().window().minimize();
		// This Statement is used to close the browser.
		// driver.close();

	}

}
