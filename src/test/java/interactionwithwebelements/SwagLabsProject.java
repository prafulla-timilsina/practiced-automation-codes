package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;


public class SwagLabsProject {

    public static void main(String[] args) {


        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        driver.get("https://www.saucedemo.com/v1/");

        WebElement userNameField = driver.findElement(By.id("user-name"));
        userNameField.sendKeys("standard_user");

        WebElement passwordField = driver.findElement(By.id("password")) ;
        passwordField.sendKeys("secret_sauce");

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        WebElement dropDownElement = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
        Select elementToSelect = new Select(dropDownElement);
        //elementToSelect.selectByVisibleText("Name (Z to A)");
        //elementToSelect.selectByVisibleText("Price (low to high)");
        elementToSelect.selectByVisibleText("Price (high to low)");


    }
}
