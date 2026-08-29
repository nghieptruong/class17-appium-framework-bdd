package stepsDefinition;

import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.PageManager;
import pages.abstracts.HomePage;
import pages.abstracts.LoginPage;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    HomePage homePage = PageManager.getHomePage(driver);
    LoginPage loginPage = PageManager.getLoginPage(driver);

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        homePage.getNavigationBar().navigateLoginPage();
    }
    @When("the user enters a valid username and password")
    public void the_user_enters_a_valid_username_and_password() {
        loginPage.enterUsername("bod@example.com");
        loginPage.enterPassword("10203040");
    }
    @When("the user submits the login form")
    public void the_user_submits_the_login_form() {
        loginPage.clickLogin();
    }
    @Then("the user should be redirected to the home page")
    public void the_user_should_be_redirected_to_the_home_page() {
        Assert.assertEquals(homePage.getTitle(), "Products", "Home Page does not display");
    }
}
