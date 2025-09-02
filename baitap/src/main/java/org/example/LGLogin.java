package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LGLogin {
    @Test
    public void main() throws InterruptedException {
        // declaration and instantiation of objects/variables
//        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Alert Message handling
        String baseURL = "https://gp1qa.lg.com/vn/login/";
        driver.get(baseURL);
        driver.findElement(By.id("email")).sendKeys("tuna3_vn1@yopmail.com");
        driver.findElement(By.id("password")).sendKeys("Admin@135");

        WebElement option = driver.findElement(By.id("checkId1"));
        option.isSelected();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"button_user-login\"]")).submit();
        Thread.sleep(5000);

//        driver.findElement(By.id("page-1f15ba0d20")).click();
//        driver.findElement(By.id("page-33ab988b57")).click();

    }
}
