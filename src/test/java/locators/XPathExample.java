package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPathExample {

    public void swagLogin() {
        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        dr.get("https://www.saucedemo.com/v1/");

        WebElement userNameField = dr.findElement(By.xpath("//input[@data-test='username']"));  // we used //tagname[@attribute='value']
        WebElement passWordField = dr.findElement(By.xpath("//input[@data-test='password']"));  // we used //tagname[@attribute='value']
        WebElement loginButton = dr.findElement(By.xpath("//input[@class='btn_action']"));      // we used //tagname[@attribute='value']

        userNameField.sendKeys("standard_user");
        passWordField.sendKeys("secret_sauce");
        loginButton.click();
    }

    public static void main(String[] args) {
        XPathExample exampleXpath = new XPathExample();
        exampleXpath.swagLogin();
    }


    }

