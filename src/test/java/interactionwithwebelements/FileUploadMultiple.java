package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUploadMultiple {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement uploadFileText = driver.findElement(By.xpath("//h2[text()='Upload Files']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()", uploadFileText);

        WebElement uploadFileButton = driver.findElement(By.id("multipleFilesInput"));
        uploadFileButton.sendKeys("C:\\Users\\ACER\\Desktop\\trace.jpg"); // right click and copy as path gareko
        uploadFileButton.sendKeys("C:\\Users\\ACER\\Desktop\\q.jpg");
        uploadFileButton.sendKeys("C:\\Users\\ACER\\Desktop\\Ab.png");

        WebElement uploadButton = driver.findElement(By.xpath("//button[text()='Upload Multiple Files']"));
        uploadButton.click();

    }
}
