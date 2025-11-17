package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class RadioButtonExample2 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String desiredValue = "Male";
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement radioButtonMale = driver.findElement(By.xpath("//input[@id='male']"));
        WebElement labelMale = driver.findElement(By.xpath("//label[text()='Male']"));

        if(labelMale.getText().equals(desiredValue)){
            radioButtonMale.click();
        }

    }
}
