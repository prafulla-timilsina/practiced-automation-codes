package interactionwithwebelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TryProject {

    public static void main(String[] args) {


       ChromeOptions options = new ChromeOptions();
       options.addArguments("--incognito"); // prevents Chrome from storing passwords


        WebDriver driver = new ChromeDriver(options);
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

        // ----------------- Step 1: Sort by Price (High to Low) -----------------
        elementToSelect.selectByVisibleText("Price (high to low)");

        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));

        List<Double> prices = new ArrayList<>();

        for (WebElement priceElement : priceElements) {
            String priceText = priceElement.getText().trim();  // remove extra spaces/newlines
            priceText = priceText.replace("$", "").trim();     // remove "$" and spaces

            if (!priceText.isEmpty()) {
                prices.add(Double.parseDouble(priceText));
            }
        }

        // Make a copy and sort descending for comparison
        List<Double> sortedPrices = new ArrayList<>(prices);
        sortedPrices.sort(Collections.reverseOrder());

       // Compare
        if (prices.equals(sortedPrices)) {
            System.out.println("✅ Prices are correctly sorted from high to low: " + prices);
        } else {
            System.out.println("❌ Prices are NOT sorted correctly!");
            System.out.println("Actual order: " + prices);
            System.out.println("Expected order: " + sortedPrices);
        }

        // ----------------- Step 2: Sort by Price (Low to High) -----------------
        elementToSelect.selectByVisibleText("Price (low to high)");

        List<WebElement> priceElementsLowToHigh = driver.findElements(By.className("inventory_item_price"));
        List<Double> pricesLowToHigh = new ArrayList<>();

        for (WebElement priceElement : priceElementsLowToHigh) {
            String priceText = priceElement.getText().trim().replace("$", "").trim();
            if (!priceText.isEmpty()) {
                pricesLowToHigh.add(Double.parseDouble(priceText));
            }
        }

        List<Double> sortedPricesLowToHigh = new ArrayList<>(pricesLowToHigh);
        Collections.sort(sortedPricesLowToHigh); // ascending order

        if (pricesLowToHigh.equals(sortedPricesLowToHigh)) {
            System.out.println("✅ Prices are correctly sorted from LOW to HIGH: " + pricesLowToHigh);
        } else {
            System.out.println("❌ Prices are NOT sorted correctly (LOW→HIGH)!");
            System.out.println("Actual: " + pricesLowToHigh);
            System.out.println("Expected: " + sortedPricesLowToHigh);
        }

        // ----------------- Step 3: Sort by Name (Z to A) -----------------
        elementToSelect.selectByVisibleText("Name (Z to A)");

        // Get all product names
        List<WebElement> nameElements = driver.findElements(By.className("inventory_item_name"));
        List<String> productNames = new ArrayList<>();

        for (WebElement nameElement : nameElements) {
            String nameText = nameElement.getText().trim();
            if (!nameText.isEmpty()) {
                productNames.add(nameText);
            }
        }

        // Sort alphabetically in reverse (Z → A)
        List<String> sortedNames = new ArrayList<>(productNames);
        sortedNames.sort(Collections.reverseOrder());

        // Compare
        if (productNames.equals(sortedNames)) {
            System.out.println("✅ Product names are correctly sorted from Z to A: " + productNames);
        } else {
            System.out.println("❌ Product names are NOT sorted correctly (Z→A)!");
            System.out.println("Actual order: " + productNames);
            System.out.println("Expected order: " + sortedNames);
        }


        // ---------------STEP 4: Sort by Name (A → Z)------------------
        elementToSelect.selectByVisibleText("Name (A to Z)");


        List<WebElement> nameElementsAtoZ = driver.findElements(By.className("inventory_item_name"));
        List<String> productNamesAtoZ = new ArrayList<>();

        for (WebElement nameElement : nameElementsAtoZ) {
            String nameText = nameElement.getText().trim();
            if (!nameText.isEmpty()) {
                productNamesAtoZ.add(nameText);
            }
        }

        List<String> sortedNamesAtoZ = new ArrayList<>(productNamesAtoZ);
        Collections.sort(sortedNamesAtoZ); // expected A→Z order

        if (productNamesAtoZ.equals(sortedNamesAtoZ)) {
            System.out.println("✅ Product names are correctly sorted from A to Z: " + productNamesAtoZ);
        } else {
            System.out.println("❌ Product names are NOT sorted correctly (A→Z)!");
            System.out.println("Actual order: " + productNamesAtoZ);
            System.out.println("Expected order: " + sortedNamesAtoZ);
        }



    }
}
