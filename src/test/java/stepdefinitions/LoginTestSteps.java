package stepdefinitions;

import com.askomdch.pages.LoginPage;
import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginTestSteps{

    private LoginPage loginPage;


    @Given("user launches the browser")
    public void userLaunchesTheBrowser() {
        loginPage = new LoginPage(Hooks.getDriver());
    }

    @When("user opens login page")
    public void user_opens_login_page() throws InterruptedException {
        loginPage.verifyAccountTab();
    }
    @When("user enter the userid and password")
    public void user_enter_the_userid_and_password() {
        loginPage.VerifyLoginFunctionality();

    }
    @Then("user see the welcome page with user name")
    public void user_see_the_welcome_page_with_user_name() {
        Assert.assertEquals(loginPage.userNameText(),"beginner_Framewor","User Name is not Matching");
    }

}
