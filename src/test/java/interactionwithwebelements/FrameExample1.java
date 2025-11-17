package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FrameExample1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice-automation.com/iframes/");
        driver.switchTo().frame("iframe-1");
        driver.findElement(By.xpath("//a[text()='API']")).click();
        driver.switchTo().defaultContent();
        driver.switchTo().frame("iframe-2");
        driver.findElement(By.xpath("//span[text()='Downloads']")).click();

    }
}
