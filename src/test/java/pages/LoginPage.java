
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter username
    public void enterUsername(String user) {
        driver.findElement(username).clear();

        if (!user.equals("empty")) {
            driver.findElement(username).sendKeys(user);
        }
    }

    // Enter password
    public void enterPassword(String pass) {
        driver.findElement(password).clear();

        if (!pass.equals("empty")) {
            driver.findElement(password).sendKeys(pass);
        }
    }

    // Click login
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // Get result
    public String getLoginResult() {

        // Check successful login
        if (driver.getCurrentUrl().contains("inventory")) {
            return "Login successful";
        }

        // Capture actual error message
        String actualError = driver.findElement(errorMessage).getText();

        // Normalize invalid credentials message
        if (actualError.contains("Username and password do not match")) {
            return "Invalid credentials";
        }

        // Normalize required fields message
        if (actualError.contains("Username is required")
                || actualError.contains("Password is required")) {
            return "Required fields";
        }

        return actualError;
    }
}
