package jenkins;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeOptions;

public class Launch {

     @Test
    public void demo() {
        System.out.println("TestNG is running inside Jenkins!");
    }

    @Test
public void launchGoogleAndGetTitle() {
    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless"); // headless mode
    options.addArguments("--no-sandbox"); // needed for some CI servers
    options.addArguments("--disable-dev-shm-usage"); // prevent memory issues
    WebDriver driver = new ChromeDriver(options);

    driver.get("https://www.google.com");
    System.out.println("Test ran successfully, Page title is: " + driver.getTitle());
    driver.quit();
}

}





