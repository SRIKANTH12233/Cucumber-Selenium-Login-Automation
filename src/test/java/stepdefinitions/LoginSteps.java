
package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;

import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("user opens the application")
    public void user_opens_application() {

        driver = DriverFactory.getDriver();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        loginPage.enterUsername(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {

        loginPage.enterPassword(password);
    }

    @When("user clicks on the Login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();
    }

    @Then("user should see {string}")
    public void user_should_see_result(String expectedResult) {

        String actualResult = loginPage.getLoginResult();

        Assert.assertTrue(
            actualResult.contains(expectedResult),
            "Expected: " + expectedResult +
            " Actual: " + actualResult
        );

        DriverFactory.quitDriver();
    }
}
