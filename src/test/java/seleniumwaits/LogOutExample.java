package seleniumwaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class LogOutExample {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // page ko all elements load huna at most 5 seconds wait gareko, elements haru 5 seconds agadi load vayo vane forcefully wait garera basdaina 5 seconds.

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


        WebElement usernameField = driver.findElement(By.xpath("//input[@name='username']")); // we used //tagname[@attribute='value']
        WebElement passWordField = driver.findElement(By.xpath("//input[@name='password']"));  // we used //tagname[@attribute='value']
        WebElement loginButton = driver.findElement(By.xpath("//button[text()=' Login ']"));

        usernameField.sendKeys("Admin");
        passWordField.sendKeys("admin123");
        loginButton.click();

        WebElement dropDown = driver.findElement(By.xpath("//img[@class='oxd-userdropdown-img']"));
        dropDown.click();



    }
}