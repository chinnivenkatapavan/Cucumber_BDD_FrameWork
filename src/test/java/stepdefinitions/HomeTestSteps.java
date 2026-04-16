package stepdefinitions;

import com.askomdch.pages.HomePage;
import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class HomeTestSteps {

    private HomePage homePage = new HomePage(Hooks.getDriver());

    @When("user opens home page")
    public void user_opens_home_page() {
        homePage.verifyHomeTab();

    }
    @Then("verify all text in Home Page")
    public void verify_all_text_in_home_page() {

        Assert.assertEquals(homePage.getTitle(),"AskOmDch – Become a Selenium automation expert!");
        Assert.assertEquals(homePage.getTextTitle(),"AskOmDch");
        Assert.assertEquals(homePage.getTextCenter(),"Raining Offers for Hot Summer!");
    }

}
