package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragAndDrop {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement dragDropLabel = driver.findElement(By.xpath("//h2[text()='Drag and Drop']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",dragDropLabel);

        WebElement dragItem = driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement dropItem = driver.findElement(By.xpath("//div[@id='droppable']"));

        Actions act = new Actions(driver);
        act.dragAndDrop(dragItem,dropItem).build().perform();

    }
}
