package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private CommonActions commonActions;
    private final By userNameTextLocator = By.xpath("(//strong)[1]");
    private final By loginButtonLocator = By.xpath("//button[text()=\"Log in\"]");

    public LoginPage(WebDriver driver){
        commonActions = new CommonActions(driver);
    }

    public void verifyAccountTab(){
        commonActions.navigatePageTab("Account");
    }

    public void VerifyLoginFunctionality(){
        commonActions.send_Data_Into_Element("username","beginner_Framework@gmail.com");
        commonActions.send_Data_Into_Element("password","1234567890");
        commonActions.clickOnElement(loginButtonLocator);
    }

    public String userNameText(){
        return commonActions.getText(userNameTextLocator);
    }

}
