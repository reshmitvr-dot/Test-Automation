package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.logging.Level;

public class TestCases {

    ChromeDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(
            ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
            "build/chromedriver.log"
        );

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testCase01() {

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Name
        WebElement nameInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@aria-labelledby='i1 i4']")
            )
        );
        nameInput.sendKeys("Crio Learner");

        // Why QA message
        long epoch = System.currentTimeMillis();
        WebElement textArea = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//textarea")
            )
        );
        textArea.sendKeys("I want to be the best QA Engineer! " + epoch);

        // Radio buttons (use label text + JS click)
        clickOption("0 - 2");
        clickOption("Java");
        clickOption("Selenium");
        clickOption("TestNG");

        // Dropdown
        WebElement dropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='MocG8c HZ3kWc mhLiyf LMgvRb KKjvXb DEh1R']")
            )
        );
        dropdown.click();
        try {
        Thread.sleep(5000); // 2 seconds
    } catch (InterruptedException e) {
    e.printStackTrace();
}

        clickOption("Mrs");

        // Date (7 days ago)
        LocalDate date = LocalDate.now().minusDays(7);
        driver.findElement(By.xpath("//input[@type='date']")).sendKeys(date.toString());

        // Time
        driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys("07");
        driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys("30");

        // Submit
        WebElement submitBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Submit']")
            )
        );
        submitBtn.click();
        //happy coding :)
        //happy 

       

        // Success message
        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]")
            )
        );

        System.out.println(successMsg.getText());
    }

    // ---------- Helper method ----------
    private void clickOption(String visibleText) {
        WebElement option = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[text()='" + visibleText + "']")
            )
        );
        driver.executeScript("arguments[0].scrollIntoView(true);", option);
        driver.executeScript("arguments[0].click();", option);
    }

    @AfterTest
    public void endTest() {
        driver.quit();
    }
}