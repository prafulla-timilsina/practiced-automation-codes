package interactionwithwebelements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AuthenticationAlertExample {

    public void authenticationAlert(){
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }

    public static void main(String[] args) {
        AuthenticationAlertExample em =new AuthenticationAlertExample();
        em.authenticationAlert();
    }

}
