package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PopUp {
    @Test
    public void main() throws NoAlertPresentException,InterruptedException {
        // declaration and instantiation of objects/variables
//        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Alert Message handling
        String baseURL = "https://demo.guru99.com/test/delete_customer.php";
        driver.get(baseURL);

        driver.findElement(By.name("cusid")).sendKeys("53920");
        driver.findElement(By.name("submit")).submit();

        // Switching to Alert
        Alert alert =driver.switchTo().alert();

        // Capturing alert message
        String alertMessage = driver.switchTo().alert().getText();

        // Displaying alert message
        System.out.println(alertMessage);
        Thread.sleep(1000);

        // Accepting alert
//        alert.accept(); // OK button
        alert.dismiss(); // Cancel button
        driver.close();
    }
}
