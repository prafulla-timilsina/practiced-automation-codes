package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class TagNameExample {
    public static void main(String[] args) {

        WebDriver dr = new ChromeDriver();
        dr.get("https://www.imdb.com/");
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        List<WebElement> tagNumber = dr.findElements(By.tagName("a"));
        System.out.println("The number of anchor tags is: "+tagNumber.size());


    }

}
