package stepdefinitions;

import com.askomdch.pages.LoginPage;
import hooks.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.List;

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
    public void user_enter_the_userid_and_password(DataTable dataTable) {
        List<String> credentials = dataTable.row(0);
        loginPage.VerifyLoginFunctionality(credentials.get(0),credentials.get(1));

    }
    @Then("user see the welcome page with user name")
    public void user_see_the_welcome_page_with_user_name() {
        Assert.assertEquals(loginPage.userNameText(),"beginner_Framework","User Name is not Matching");
    }

    @And("user enter {string} and {string}")
    public void userEnterAnd(String userID, String passwordID) {

        loginPage.VerifyLoginFunctionality(userID,passwordID);
    }


    @Then("user see verify login fails {string}and successfully")
    public void userSeeVerifyLoginFailsAndSuccessfully(String errorMessage) {
        if (!errorMessage.isEmpty()){
            Assert.assertEquals(loginPage.getErrorMessage(),errorMessage);
        }
        else {
            Assert.assertEquals(loginPage.userNameText(),"beginner_Framework");
        }
    }
}
