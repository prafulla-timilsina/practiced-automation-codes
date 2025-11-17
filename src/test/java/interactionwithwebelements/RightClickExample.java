package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class RightClickExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));

        Actions act = new Actions(driver);
        act.contextClick(rightClick).build().perform();

        WebElement quitClick = driver.findElement(By.xpath("//span[text()='Quit']"));
        act.moveToElement(quitClick).click().build().perform();

        driver.switchTo().alert().accept();
    }
}
