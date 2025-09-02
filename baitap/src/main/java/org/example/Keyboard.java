package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Keyboard {
    @Test
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "http://www.facebook.com/";
        driver.get(baseURL);

        WebElement txtUsserName = driver.findElement(By.id("email"));

        Actions builder = new Actions(driver);
        Action seriesofActions = builder.moveToElement(txtUsserName)
                .click()
                .keyDown(txtUsserName, Keys.SHIFT)
                .sendKeys(txtUsserName, "hello")
                .keyUp(txtUsserName,  Keys.SHIFT)
                .doubleClick(txtUsserName)
                .contextClick()
                .build();

        seriesofActions.perform();
        driver.close();
    }
}
