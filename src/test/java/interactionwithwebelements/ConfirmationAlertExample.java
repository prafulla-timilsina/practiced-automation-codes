package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ConfirmationAlertExample {
    public void confirmationAlert(){
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement confirmationAlertButton = driver.findElement(By.xpath("//button[@id='confirmBtn']"));
        confirmationAlertButton.click();

        driver.switchTo().alert().dismiss();
    }

    public static void main(String[] args) {
        ConfirmationAlertExample em = new ConfirmationAlertExample();
        em.confirmationAlert();
    }
}



