package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class OrangeTest {

    public void orangeHRMLogin(){

        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        dr.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement userField = dr.findElement(By.cssSelector("input[name='username']")); // tagname[attribute=value] use gareko
        WebElement passField = dr.findElement(By.cssSelector("input[placeholder='Password']"));
        WebElement loginBtn = dr.findElement(By.cssSelector("button[type='submit']"));

       //WebElement userField = dr.findElement(By.name("username"));
       //WebElement passField = dr.findElement(By.name("password"));
       //WebElement loginBtn = dr.findElement(By.className("oxd-button")); // "oxd-button oxd-button--medium oxd-button--main orangehrm-login-button", yo whole rakhne haina,rakhna pare space lai remove garera dot le join garne


        userField.sendKeys("Admin");
        passField.sendKeys("admin123");
        loginBtn.click();


    }

    public static void main(String[] args) {
        OrangeTest orPage = new OrangeTest();
        orPage.orangeHRMLogin();
    }
}
