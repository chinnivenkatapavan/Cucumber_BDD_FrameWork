package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommonActions {

    private final WebDriver driver;
    public CommonActions(WebDriver driver){
        this.driver=driver;
    }

    public void navigatePageTab(String tabName){
        driver.findElement(By.xpath("//a[@class=\"menu-link\" and text()='"+tabName+"']")).click();
    }

    public void clickOnElement(By by){
        driver.findElement(by).click();
    }

    public void sendTextOnElement(By by,String text){
        driver.findElement(by).sendKeys(text);
    }

    public void send_Data_Into_Element(String id, String textdata){
        if(!(driver.findElement(By.id(id)).getText().isEmpty())){
            driver.findElement(By.id(id)).clear();
        }
        driver.findElement(By.id(id)).sendKeys(textdata);
    }

    public String getText(By by){
        return driver.findElement(by).getText();
    }

    public String getTitlePage(){
        return driver.getTitle();
    }



}
