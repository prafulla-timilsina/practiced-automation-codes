package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class RadioButtonExample3 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String desiredValue = "Male";
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement radioButtonMale = driver.findElement(By.xpath("//input[@id='male']"));
        List<WebElement> labelNames = driver.findElements(By.xpath("//label[@class='form-check-label']"));

        for (WebElement labelName : labelNames) {
            String nameLabel = labelName.getText();
            System.out.println(nameLabel); // print gareko matra

            if (nameLabel.equals(desiredValue)) {
                radioButtonMale.click();
            }
        }
    }
}
