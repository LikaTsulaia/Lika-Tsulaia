import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void alertWithTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");


        driver.findElement(By.linkText("Alert with Textbox")).click();


        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#Textbox button"))).click();


        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String name = "Lika Tsulaia";
        alert.sendKeys(name);
        alert.accept();


        WebElement result = driver.findElement(By.id("demo1"));
        String resultText = result.getText();
        Assert.assertTrue(resultText.contains(name),
                "Result text does not contain the provided name. Found: " + resultText);
    }
}
