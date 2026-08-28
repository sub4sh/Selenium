package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class basepage {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Initialize ChromeDriver
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Navigate to AUT (Application Under Test)
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

//    @AfterMethod
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();  // Close browser after each test
//        }
//    }
}
