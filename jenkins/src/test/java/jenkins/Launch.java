package jenkins;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;

public class Launch {

     @Test
    public void demo() {
        System.out.println("TestNG is running inside Jenkins!");
    }

    @Test
    public void launchGoogleAndGetTitle() {
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Print page title
        System.out.println("Test ran successfully, Page title is: " + driver.getTitle());

        // Close browser
        driver.quit();
    }
}



