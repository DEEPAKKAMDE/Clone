package seleniumpackage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Test11 {
    public static void main(String[] args) {
      
        WebDriver driver = new ChromeDriver();

        driver.get("https://testpages.herokuapp.com/styled/basic-html-form-test.html");
        driver.manage().window().maximize();

        // locate all radio buttons
        List<WebElement> radios = driver.findElements(By.cssSelector("input[type='radio']"));

        // locate all labels next to radios (parent <td> or surrounding text)
        List<WebElement> labels = driver.findElements(By.xpath("//input[@type='radio']/following-sibling::text()"));

        // iterate and check text
        for (int i = 0; i < radios.size(); i++) {
            WebElement radio = radios.get(i);

            // some labels may appear as text nodes, so safer way:
            String labelText = radio.findElement(By.xpath("./following-sibling::label")).getText();

            if (labelText.equalsIgnoreCase("radio2")) {   // <-- your validation text
                if (radio.isDisplayed() && radio.isEnabled()) {
                    radio.click();
                    System.out.println("Clicked on: " + labelText);
                }
                break;
            }
        }

        driver.quit();
    }
}
