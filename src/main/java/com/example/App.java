package com.example;

import java.time.Duration;

import org.bouncycastle.asn1.dvcs.Data;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App 
{   getDriver driver = new getDriver();
    public void waitFor(WebDriver driver , int time){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }
    public String getTitle(){
         WebDriver driver = this.driver.chromeWebDriver();
        // WebDriverManager.chromiumdriver().setup();
        // WebDriver driver =  new ChromeDriver();

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Web Title: " + title);
        driver.quit();
        return title;

    }
    public String search() throws InterruptedException{
        WebDriver driver = this.driver.chromeWebDriver();
        driver.get(("https://www.google.com"));
        WebElement searchBox = driver.findElement(By.id("APjFqb"));
        searchBox.sendKeys("github amrit0452");
        this.waitFor(driver,2000);
        searchBox.submit();

        String currentUrl = driver.getCurrentUrl().toString();
        this.waitFor(driver, 2000);
        System.out.println("Current URL: " + currentUrl);
        driver.quit();
        return currentUrl;
    }
    public static void main( String[] args ) throws InterruptedException
    {   
        // WebDriverManager.chromedriver().setup();
        
        // // Create WebDriver instance
        // WebDriver driver = new ChromeDriver();

        // Navigate to website
        // driver.get("https://www.google.com");

        // // Print title to verify
        // System.out.println("Page Title: " + driver.getTitle());

        // Close browser
        // driver.quit();
        App app = new App();
        // app.search();
        DatabaseManager manager = DatabaseManager.getInstance();
        DatabaseManager manager2 = DatabaseManager.getInstance();

        System.out.println(manager == manager2);


        System.out.println( "Hello World!" );
    }
}
