package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JanaAsthaProject {

    public static void main(String[] args) {

        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.janaaastha.com/");


        WebElement firstClick = driver.findElement(By.xpath("//ul[contains(@class,'header__section-nav-menu')]//a[@href='/category/samaj']"));
        firstClick.click();
        WebElement secondClick = driver.findElement(By.xpath("//ul[@class='header__section-nav-menu']//a[text()='बागमती']"));
        secondClick.click();


    }
}
