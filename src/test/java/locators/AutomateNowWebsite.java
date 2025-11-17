package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateNowWebsite {
    public static void main(String[] args) {

        WebDriver dr =new ChromeDriver();
        dr.get("https://practice-automation.com/form-fields/");

        WebElement linkTe = dr.findElement(By.linkText("entering text into an input field"));
        linkTe.click();

        WebElement partLinkTe = dr.findElement(By.partialLinkText("using Cypress"));
        partLinkTe.click();



    }

}
