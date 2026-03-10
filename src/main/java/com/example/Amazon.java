package com.example;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Amazon {
    getDriver driver = new getDriver();

    public void waitFor(WebDriver driver, int time){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));        
    }



    public String validateMessageLength(String email){
        WebDriver driver = this.driver.chromeWebDriver();
        driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2Fref%3Dnav_ya_signin&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
        

        WebElement emailBox = driver.findElement(By.id("ap_email_login"));
        emailBox.sendKeys(email);
        this.waitFor(driver, 2000);

        // WebElement messageBox = driver.findElement(By.id("message"));
        // messageBox.sendKeys(message);
        // this.waitFor(driver, 2000);

        WebElement submitButton = driver.findElement(By.className("a-button-input"));
        submitButton.click();
        this.waitFor(driver, 2000);

        //Handle alerts
        // Alert alert = driver.switchTo().alert();
        // String alertText = alert.getText();
        // alert.accept();

        // if(!alertText.startsWith("Message received")){
        //     return false;

        // }

        // System.out.println("Alert Text: " + alertText);
        WebElement invalidAlert = driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div/div/span/form/div[4]/div/div"));
        String invalidTextMessage = invalidAlert.getText();
        System.out.println("Extracting the data : " + invalidTextMessage);
        driver.quit();
        return invalidTextMessage;
    }
}
