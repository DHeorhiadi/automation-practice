package smartHomeTest;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import  org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BrowserTest {
    @Test
    void openSiteAndCheckTitle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");
        String actualTitle = driver.getTitle();
        String expectedTitle = "Example Domain";
        assertEquals(expectedTitle, actualTitle);
        driver.quit();
    }
}