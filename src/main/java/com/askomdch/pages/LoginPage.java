package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private CommonActions commonActions;
    private final By userNameTextLocator = By.xpath("(//strong)[1]");
    private final By loginButtonLocator = By.xpath("//button[text()=\"Log in\"]");
    private final By errorMessage = By.xpath("//ul[@role=\"alert\"]");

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

    public void VerifyLoginFunctionality(String userID,String passwordID){
        commonActions.send_Data_Into_Element("username",userID);
        commonActions.send_Data_Into_Element("password",passwordID);
        commonActions.clickOnElement(loginButtonLocator);
    }

    public String userNameText(){
        return commonActions.getText(userNameTextLocator);
    }

    public String getErrorMessage(){
        return commonActions.getText(errorMessage);
    }



}
