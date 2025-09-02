package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebTable1 {
    @Test
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://demo.guru99.com/test/write-xpath-table.html";
        driver.get(baseURL);

        String innerText = driver.findElement(By.xpath("/html/body/center/table/tbody/tr[1]/td[2]")).getText();
        System.out.println(innerText);
        driver.quit();
    }
}
