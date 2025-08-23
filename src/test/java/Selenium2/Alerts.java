package Selenium2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class AlertsAndFormsTest {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            // 1. Accesează pagina principală
            driver.get("https://testpages.herokuapp.com/styled/index.html");

            // === ALERTS SECTION ===
            try {
                driver.findElement(By.linkText("Alerts (JavaScript)")).click();
                // Caută un element inexistent intenționat
                WebElement fakeElement = driver.findElement(By.id("elementCareNuExista"));
                fakeElement.click();
            } catch (NoSuchElementException e) {
                takeScreenshot(driver, "alerts_error.png");
                System.out.println("Eroare în pagina Alerts: " + e.getMessage());
            }

            // Revenim la pagina principală
            driver.navigate().back();

            // === HTML FORMS SECTION ===
            try {
                driver.findElement(By.linkText("HTML Form Example")).click();
                // Caută un element inexistent intenționat
                WebElement fakeElement2 = driver.findElement(By.name("elementInexistent"));
                fakeElement2.sendKeys("Test");
            } catch (NoSuchElementException e) {
                takeScreenshot(driver, "forms_error.png");
                System.out.println("Eroare în pagina Forms: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Altă eroare generală: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser închis.");
        }
    }

    // Funcție pentru a face un screenshot
    public static void takeScreenshot(WebDriver driver, String fileName) {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File src = screenshot.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(src, new File("./" + fileName));
            System.out.println("Screenshot salvat ca: " + fileName);
        } catch (IOException e) {
            System.out.println("Nu s-a putut salva screenshot-ul: " + e.getMessage());
        }
    }
}
