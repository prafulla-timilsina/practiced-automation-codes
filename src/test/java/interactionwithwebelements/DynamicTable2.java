package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DynamicTable2 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement dynamicTableLabel = driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));

        JavascriptExecutor table = (JavascriptExecutor) driver;
        table.executeScript("arguments[0].scrollIntoView()",dynamicTableLabel);

        List<WebElement> totalNumberOfRows = driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr"));
        System.out.println("The total number of rows in table: "+totalNumberOfRows.size());

        for(int row=1; row<=totalNumberOfRows.size();row++){
            WebElement tableColumn = driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+row+"]/td[1]"));
            if(tableColumn.getText().equals("Firefox")){
                String memoryInTable = driver.findElement(By.xpath("//td[text()='Firefox']//following-sibling::td[contains(text(),'MB') and not(contains(text(),'MB/s'))]")).getText();
                System.out.println(memoryInTable);
                String comparingValue = driver.findElement(By.xpath("//p[text()='Memory Size of Firefox process: ']")).getText();
                System.out.println(comparingValue);
                if(comparingValue.contains(memoryInTable)) {
                    System.out.println("Both have the same value");
                }
                else {
                    System.out.println("Both are different values");
                    break;
                }
            }
        }


    }
}
