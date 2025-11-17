package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DoubleClick {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement doubleClickLabel = driver.findElement(By.xpath("//h2[text()='Double Click']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",doubleClickLabel);

        WebElement fieldOne = driver.findElement(By.xpath("//input[@id='field1']"));
        fieldOne.clear();
        fieldOne.sendKeys("Hello Everyone");

        WebElement copyButton = driver.findElement(By.xpath("//button[text()='Copy Text']"));

        Actions act = new Actions(driver);
        act.doubleClick(copyButton).build().perform();

    }
}
