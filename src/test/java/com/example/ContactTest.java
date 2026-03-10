package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ContactTest {
    Contact c;
    getDriver driver;
    WebDriver webDriver;

    @BeforeEach
    public void setup() {
        c = new Contact();
        driver = new getDriver();
        webDriver = this.driver.chromeWebDriver();
    }

    @AfterEach
    public void tearDown() {
        if (webDriver != null) {
            webDriver.quit();
        }
    }

    static class creds{
        String email;
        String message;
        
        creds(String email, String message){
            this.email = email;
            this.message = message;
        }
    }
    static Stream<creds> provideTestData(){
        return Stream.of(
            new creds("aaryan@gmail.com", "aryan14032006"),
            new creds("arush@gmail.com", "arush1234567"),
            new creds("kirti@gmail.com", "kirti45635735")
        );
    }

    // @ParameterizedTest
    @MethodSource("provideTestData")
    public void testMethodValidateMessageLength(creds cred) {
        webDriver.get("http://localhost:3000/contact.html");
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        WebElement emailBox = webDriver.findElement(By.id("email"));
        emailBox.sendKeys(cred.email);
        WebElement messageBox = webDriver.findElement(By.id("message"));
        messageBox.sendKeys(cred.message);
        WebElement submitButton = webDriver.findElement(By.className("btn-primary"));
        submitButton.click();

        Alert alert = webDriver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        System.out.println(alertText);
        assertEquals("Message received successfully", alertText);
    }

    // @ParameterizedTest
    @CsvSource({
        "aaryan@gmail.com, aryan14032006",
        "arush@gmail.com, arush1234567",
        "kirti@gmail.com, kirti4563456"
    })
    public void testValidateMessageLength(String email, String message) {
        webDriver.get("http://localhost:3000/contact.html");

        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

        WebElement emailBox = webDriver.findElement(By.id("email"));
        emailBox.sendKeys(email);

        WebElement messageBox = webDriver.findElement(By.id("message"));
        messageBox.sendKeys(message);

        WebElement submitButton = webDriver.findElement(By.className("btn-primary"));
        submitButton.click();

        Alert alert = webDriver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        
        assertEquals("Message received successfully", alertText);
    }
}









// package com.example;

// import static org.junit.Assert.assertFalse;
// import static org.junit.Assert.assertTrue;

// import org.junit.Test;

// public class ContactTest {
//     Contact c = new Contact();

//     public class creds {
//         String email;
//         String message;
    
//         creds(String email, String message){
//             this.email = email;
//             this.message = message;
//         }

//     }
//     @Test
//     public void testValidateMessageLength(){
//         boolean result = c.validateMessageLength("amrit@gmail.com", "amrit");
//         assertTrue(result);
//     }
// }
