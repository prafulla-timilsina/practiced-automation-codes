package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class SwagLabsTestB {
    public static void main(String[] args) {
        WebDriver dr = new ChromeDriver();

        dr.get("https://www.saucedemo.com/v1/");

        WebElement userNameField = dr.findElement(By.name("user-name")) ;
        WebElement passwordField = dr.findElement(By.id("password")) ;
        WebElement loginButton = dr.findElement(By.className("btn_action"));


        userNameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();


        System.out.println(dr.getTitle());
        System.out.println(dr.getCurrentUrl());

        // List<WebElement> listOFItems = dr.findElements(By.id("  "));



    }
}
