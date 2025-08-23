package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void loginValidUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click pe "Make Appointment" care duce la pagina de login
        WebElement makeAppointmentBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("btn-make-appointment")));
        makeAppointmentBtn.click();

        // Completează user valid
        WebElement usernameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("txt-username")));
        usernameInput.sendKeys("John Doe"); // user valid (exemplu)

        WebElement passwordInput = driver.findElement(By.id("txt-password"));
        passwordInput.sendKeys("ThisIsNotAPassword"); // parola validă

        WebElement loginBtn = driver.findElement(By.id("btn-login"));
        loginBtn.click();

        // Așteaptă să apară pagina cu programări (de exemplu, verifică un element specific)
        WebElement appointmentHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Make Appointment')]"))
        );

        Assert.assertTrue(appointmentHeader.isDisplayed(), "Login valid a eșuat - nu s-a ajuns pe pagina Make Appointment.");
    }

    @Test
    public void loginInvalidUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click pe "Make Appointment" care duce la pagina de login
        WebElement makeAppointmentBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("btn-make-appointment")));
        makeAppointmentBtn.click();

        // Completează user invalid
        WebElement usernameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("txt-username")));
        usernameInput.sendKeys("invalidUser");

        WebElement passwordInput = driver.findElement(By.id("txt-password"));
        passwordInput.sendKeys("wrongPassword");

        WebElement loginBtn = driver.findElement(By.id("btn-login"));
        loginBtn.click();

        // Așteaptă să apară mesajul de eroare
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".lead.text-danger"))
        );

        String actualErrorText = errorMsg.getText();
        System.out.println("Mesaj eroare login: " + actualErrorText);

        Assert.assertTrue(actualErrorText.contains("Login failed! Please ensure the username and password are valid."),
                "Mesajul de eroare nu corespunde");
    }
}
