package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PromptAlertExample {
    public void promptAlert(){
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement promptAlertButton = driver.findElement(By.xpath("//button[@id='promptBtn']"));
        promptAlertButton.click();

        driver.switchTo().alert().sendKeys("Prafulla Timilsina");
        driver.switchTo().alert().accept();
    }

    public static void main(String[] args) {
        PromptAlertExample em = new PromptAlertExample();
        em.promptAlert();
    }
}
