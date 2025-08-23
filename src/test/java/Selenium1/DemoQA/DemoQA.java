package DemoQA;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DemoQA {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/elements");
    }

    @Test
    public void interactWithElements() throws InterruptedException {


        driver.findElement(By.xpath("//span[text()='Text Box']")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("userName")).sendKeys("Claudiu");
        Thread.sleep(1000);

        driver.findElement(By.id("userEmail")).sendKeys("claudiu@test.com");
        Thread.sleep(1000);

        driver.findElement(By.id("currentAddress")).sendKeys("Adresa curentă");
        Thread.sleep(1000);

        driver.findElement(By.id("permanentAddress")).sendKeys("Adresa permanentă");
        Thread.sleep(1000);

        driver.findElement(By.id("submit")).click();
        Thread.sleep(2000);


        driver.findElement(By.xpath("//span[text()='Check Box']")).click();
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("button[title='Expand all']")).click();
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("label[for='tree-node-home']")).click();
        Thread.sleep(2000);


        driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("label[for='yesRadio']")).click();
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("label[for='impressiveRadio']")).click();
        Thread.sleep(1000);

        // WEB TABLES
        driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("addNewRecordButton")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("firstName")).sendKeys("Claudiu");
        Thread.sleep(500);
        driver.findElement(By.id("lastName")).sendKeys("Ciovarnache");
        Thread.sleep(500);
        driver.findElement(By.id("userEmail")).sendKeys("claudiu@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("age")).sendKeys("32");
        Thread.sleep(500);
        driver.findElement(By.id("salary")).sendKeys("7000");
        Thread.sleep(500);
        driver.findElement(By.id("department")).sendKeys("QA");
        Thread.sleep(500);

        driver.findElement(By.id("submit")).click();
        Thread.sleep(2000);


        driver.findElement(By.xpath("//span[text()='Links']")).click();
        Thread.sleep(1000);

        WebElement homeLink = driver.findElement(By.id("simpleLink"));
        System.out.println("Text link: " + homeLink.getText());
        homeLink.click();
        Thread.sleep(2000);


        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }

        Thread.sleep(2000);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
