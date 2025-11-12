import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FormTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void fillFormTest() {
        driver.get("https://demoqa.com/automation-practice-form");


        driver.findElement(By.id("firstName")).sendKeys("Lika");
        driver.findElement(By.id("lastName")).sendKeys("Tsulaia");
        driver.findElement(By.id("userEmail")).sendKeys("LikaTsulaia@gmail.com");


        WebElement femaleRadio = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("label[for='gender-radio-2']")));
        femaleRadio.click();


        driver.findElement(By.id("userNumber")).sendKeys("203681945");


        driver.findElement(By.id("dateOfBirthInput")).click();
        Select month = new Select(driver.findElement(By.className("react-datepicker__month-select")));
        month.selectByVisibleText("August");
        Select year = new Select(driver.findElement(By.className("react-datepicker__year-select")));
        year.selectByVisibleText("2005");
        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day--021')]")).click();


        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        subjectInput.sendKeys("Art");
        subjectInput.sendKeys(Keys.ENTER);


        WebElement hobbies = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("label[for='hobbies-checkbox-3']")));
        hobbies.click();


        driver.findElement(By.id("currentAddress")).sendKeys("Tbilisi, Georgia");


        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,250)");


        WebElement state = driver.findElement(By.id("react-select-3-input"));
        state.sendKeys("Georgia");
        state.sendKeys(Keys.ENTER);

        WebElement city = driver.findElement(By.id("react-select-4-input"));
        city.sendKeys("Tbilisi");
        city.sendKeys(Keys.ENTER);


        driver.findElement(By.id("submit")).click();


        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
        Assert.assertTrue(modal.isDisplayed(), "Pop-up did not appear!");


        String modalText = modal.getText();
        Assert.assertTrue(modalText.contains("Lika Tsulaia"), "Name not found!");
        Assert.assertTrue(modalText.contains("LikaTsulaia@gmail.com"), "Email not found!");
        Assert.assertTrue(modalText.contains("Female"), "Gender not found!");
        Assert.assertTrue(modalText.contains("203681945"), "Mobile number not found!");
        Assert.assertTrue(modalText.contains("21 August,2005"), "Date of birth not found!");
        Assert.assertTrue(modalText.contains("Art"), "Subject not found!");
        Assert.assertTrue(modalText.contains("Drawing"), "Hobby not found!");
        Assert.assertTrue(modalText.contains("Georgia Tbilisi"), "State and City not found!");
    }
}
