package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class StaticTableExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement staticTableLabel = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));

        JavascriptExecutor table = (JavascriptExecutor) driver;
        table.executeScript("arguments[0].scrollIntoView()",staticTableLabel);

        //Identify the total number of rows of the table
        List<WebElement> numberOfRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println("The total number of rows in the table is: " + numberOfRows.size());

        //Identify the total number of columns of the table
        List<WebElement> numberOfColumns = driver.findElements(By.xpath("//table[@name='BookTable']//th"));
        System.out.println("The total number of columns in the table is: " + numberOfColumns.size());

        //Find all the data of the table
        for(int row =2; row<=numberOfRows.size();row++){
            for(int column =1; column<= numberOfColumns.size();column++){
                String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]/td["+column+"]")).getText();
                System.out.println(data);
            }
        }


    }
}
