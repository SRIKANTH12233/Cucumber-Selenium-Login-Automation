
package stepdefinitions;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utilities.DriverFactory;

public class Hooks {

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();

        try {
            if (scenario.isFailed()) {

                byte[] screenshot =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                    screenshot,
                    "image/png",
                    "Failed Scenario Screenshot"
                );

                System.out.println("Screenshot attached to report!");
            }

        } finally {
            DriverFactory.quitDriver();
        }
    }
}
