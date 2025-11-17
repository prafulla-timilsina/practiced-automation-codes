package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class DropDownExample {

    public void simpleDropdown(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement countryDropdown = driver.findElement(By.xpath("//label[text()='Country:']"));


        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",countryDropdown);


        WebElement dropDownELement = driver.findElement(By. xpath("//select[@id='country']"));
        Select elemenToSelect = new Select(dropDownELement);

        //elemenToSelect.selectByVisibleText("Japan");
        //elemenToSelect.selectByIndex(9);
        elemenToSelect.selectByValue("brazil");

    }

    public void hiddenDropdown(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement userNameField = driver.findElement(By.xpath("//input[@name='username']"));
        WebElement passWordField= driver.findElement(By.xpath("//input[@name='password']"));
        WebElement loginButton = driver.findElement(By.xpath("//button[text()=' Login ']"));

        userNameField.sendKeys("Admin");
        passWordField.sendKeys("admin123");
        loginButton.click();

        WebElement sideBarOption = driver.findElement(By.xpath("//span[text()='PIM']"));
        sideBarOption.click();

        WebElement hiddenDropdown = driver.findElement(By.xpath("//label[text()='Job Title']/parent::div/following-sibling::div"));
        hiddenDropdown.click();

        WebElement optionOFDropdown = driver.findElement(By.xpath("//span[text()='Financial Analyst']"));
        optionOFDropdown.click();
    }

    public static void main(String[] args) {
        DropDownExample drpExample = new DropDownExample();
        //drpExample.simpleDropdown();
        drpExample.hiddenDropdown();

    }
}
