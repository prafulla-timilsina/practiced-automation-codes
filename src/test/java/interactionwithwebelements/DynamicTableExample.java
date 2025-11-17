package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DynamicTableExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://practice.expandtesting.com/dynamic-table");
        List<WebElement>totalNumberOfRows = driver.findElements(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr"));

        for(int row=1; row<=totalNumberOfRows.size();row++){
            WebElement tableColumn = driver.findElement(By.xpath("//table[@class=\"table table-striped\"]//tbody//tr["+row+"]/td[1]"));
            if(tableColumn.getText().equals("Chrome")){
                String cpuLoadInTable = driver.findElement(By.xpath("//td[text()='Chrome']/following-sibling::td[contains(text(),'%')]")).getText();
                System.out.println(cpuLoadInTable);
                String comparingValue = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
                System.out.println(comparingValue);
                if(comparingValue.contains(cpuLoadInTable)) {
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

