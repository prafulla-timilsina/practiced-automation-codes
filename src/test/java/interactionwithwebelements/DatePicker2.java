package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DatePicker2 {
    public static void main(String[] args) {

        //concept of dropdown and datepicker, combined
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement datePicker1 = driver.findElement(By.cssSelector("input#datepicker")); // just to scroll upto there

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView()",datePicker1);

        WebElement calendar = driver.findElement(By.cssSelector("input#txtDate"));
        calendar.click();

        String year = "2029";
        String month = "May";
        String day = "22";

        WebElement monthPicker  = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
        Select selectMonth = new Select(monthPicker);
        selectMonth.selectByVisibleText(month);

        WebElement yearPicker =driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
        Select selectYear = new Select(yearPicker);
        selectYear.selectByVisibleText(year);


        List<WebElement> totalNumberOfDays = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td/a"));
        for(WebElement date:totalNumberOfDays){
            String singleDay = date.getText();
            if (singleDay.equals(day)){
                date.click();
                break; //stops after selecting the date, not necessary
            }
        }

    }
}
