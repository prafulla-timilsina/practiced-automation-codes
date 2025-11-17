package locators;

import org.openqa.selenium.By;  //automatically appears or click import
import org.openqa.selenium.WebDriver;    //automatically appears or click import
import org.openqa.selenium.WebElement;   //automatically appears or click import
import org.openqa.selenium.chrome.ChromeDriver;   // automatically appears or click import
import java.util.List;  // automatically appears or click import

public class SwagLabsTest {
    public static void main(String[] args) {
        WebDriver dr = new ChromeDriver(); // WebDriver is an interface, dr is object created

        dr.get("https://www.saucedemo.com/v1/index.html"); // Go to this URL,get use garera we go to URL
        // dr.findElement(By.id("user-name")) ;  // findElement method use gareko to find username field,yesle webelement dinxa hamlai
        WebElement userNameField = dr.findElement(By.id("user-name")) ; //web element lai userNameField variable ma assign gareko, WebElement is data type
        WebElement passwordField = dr.findElement(By.id("password")) ;
        WebElement loginButton = dr.findElement(By.id("login-button"));

        // now action perform garna paryo, sendkeys method use garera value pass gareko, sendkeys le input fields ma text type garxa
        userNameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        //dr.getTitle(); // login vayepaxi page ko title dinxa, mouse hover garne getTitle ma string dekaucha
        //dr.getCurrentUrl(); // login vaye paxi ko url dinxa , mouse hover garne getCurrentUrl ma string dekhaucha

        System.out.println(dr.getTitle()); // page ko title print garxa
        System.out.println(dr.getCurrentUrl()); //current url print garxa

        // List<WebElement> listOFItems = dr.findElements(By.id("  "));



    }
}
