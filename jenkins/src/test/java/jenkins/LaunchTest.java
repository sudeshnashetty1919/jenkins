package jenkins;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;

public class LaunchTest {

    @Test
    public void demo() {
        System.out.println("✅ TestNG is running inside Jenkins!");
    }
    @Test
public void launchGoogleAndGetTitle() {
    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless", "--no-sandbox", "--disable-dev-shm-usage");
    WebDriver driver = new ChromeDriver(options);

    driver.get("https://www.google.com");
    System.out.println("✅ Test ran successfully, Page title is: " + driver.getTitle());

    driver.quit();
}


    
}



