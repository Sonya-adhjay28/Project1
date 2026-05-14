package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginSteps {
    static WebDriver driver;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("User enters valid email and valid password")
    public void user_enters_valid_email_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters valid email and invalid password")
    public void user_enters_valid_email_and_invalid_password() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
    }

    @When("User enters invalid email and valid password")
    public void user_enters_invalid_email_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters invalid email and invalid password")
    public void user_enters_invalid_email_and_invalid_password() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
    }

    @When("User enters empty email and valid password")
    public void user_enters_empty_email_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters valid email and empty password")
    public void user_enters_valid_email_and_empty_password() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("");
    }

    @When("User enters locked user and valid password")
    public void user_enters_locked_user_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters problem user and valid password")
    public void user_enters_problem_user_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("problem_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters performance glitch user and valid password")
    public void user_enters_performance_glitch_user_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User enters visual user and valid password")
    public void user_enters_visual_user_and_valid_password() {
        driver.findElement(By.id("user-name")).sendKeys("visual_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("User click on sign in")
    public void user_click_on_sign_in() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("inventory.html"));
        driver.quit();
    }

    @Then("User should see error message {string}")
    public void user_should_see_error_message(String expectedError) {
        String actualError = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertEquals(actualError, expectedError);
        driver.quit();
    }
}