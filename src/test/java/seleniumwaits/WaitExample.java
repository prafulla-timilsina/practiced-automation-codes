package seleniumwaits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitExample {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Thread.sleep(5000);
        WebElement usernameField = driver.findElement(By.xpath("//input[@name='username']")); // we used //tagname[@attribute='value']
        WebElement passWordField = driver.findElement(By.xpath("//input[@name='password']"));  // we used //tagname[@attribute='value']
        WebElement loginButton = driver.findElement(By.xpath("//button[text()=' Login ']"));

        usernameField.sendKeys("Admin");
        Thread.sleep(5000);
        passWordField.sendKeys("admin123");
        Thread.sleep(5000);
        loginButton.click();

    }
}
