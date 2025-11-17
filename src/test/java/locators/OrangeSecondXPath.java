package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class OrangeSecondXPath {

    public void orangeHRMLogin(){

        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        dr.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement userField = dr.findElement(By.xpath("//input[@name='username']")) ;
        WebElement passField = dr.findElement(By.xpath("//input[@name='password']"));
        WebElement loginBtn = dr.findElement(By.xpath("//button[@type='submit']"));



        userField.sendKeys("Admin");
        passField.sendKeys("admin123");
        loginBtn.click();


    }

    public static void main(String[] args) {
        OrangeSecondXPath orPage = new OrangeSecondXPath();
        orPage.orangeHRMLogin();
    }
}
