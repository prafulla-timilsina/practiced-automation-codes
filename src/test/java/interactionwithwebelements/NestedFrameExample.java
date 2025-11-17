package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class NestedFrameExample {
    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.automationtesting.in/Frames.html");


        WebElement linkTe = driver.findElement(By.linkText("Iframe with in an Iframe"));
        linkTe.click();

        WebElement iframe1 = driver.findElement(By.xpath("//div[@id='Multiple']/iframe"));
        driver.switchTo().frame(iframe1);

        WebElement iframe2 = driver.findElement(By.xpath("//h5[text()='Nested iFrames']/following-sibling::iframe"));
        // Do not use src="MultipleFrames.html", style="float: left;height: 300px;width:600px", src, style yesto use nagarne
        //WebElement iframe2 = driver.findElement(By.xpath("//div[@class='iframe-container']//iframe"));
        driver.switchTo().frame(iframe2);

        WebElement textInside2 = driver.findElement(By.cssSelector("input[type='text']"));
        textInside2.sendKeys("Prafulla");

        //driver.switchTo().parentFrame();    --This is not necessary.

        driver.switchTo().defaultContent();

        WebElement linkTwo = driver.findElement(By.xpath("//a[text()='Single Iframe ']"));
        linkTwo.click();

        driver.switchTo().frame("SingleFrame");

        WebElement textInside3 = driver.findElement(By.xpath("//input[@type='text']"));
        textInside3.sendKeys("P.Timilsina");


    }
}
