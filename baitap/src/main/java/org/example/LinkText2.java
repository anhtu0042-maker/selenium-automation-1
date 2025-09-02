package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LinkText2 {
    @Test
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "http://demo.guru99.com/test/accessing-link.html";
        driver.get(baseURL);

        driver.findElement(By.partialLinkText("click here")).click();
        System.out.println("Title of page is: " + driver.getTitle());
        driver.quit();
    }
}
