package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorsExample2 {

    public void swagLabsLogin(){   // method create gareko swagLabsLogin vanne
        WebDriver dr = new ChromeDriver();
        dr.manage().window().maximize();

        dr.get("https://www.saucedemo.com/v1/");

        WebElement userNameField = dr.findElement(By.cssSelector("input[placeholder='Username']"));  //tagname[attribute=value] use gareko
        WebElement passWordField = dr.findElement(By.cssSelector("input.form_input[placeholder='Password']"));   //tagname.classname[attribute=value] use gareko
        WebElement loginButton = dr.findElement(By.cssSelector("input#login-button[value='LOGIN']"));  //tagname#id[attribute=value] use gareko

        userNameField.sendKeys("standard_user");
        passWordField.sendKeys("secret_sauce");
        loginButton.click();

    }

    public static void main(String[] args) {
        CSSSelectorsExample2 swagPage = new CSSSelectorsExample2(); // class ko object banako to call method
        swagPage.swagLabsLogin();
    }

}