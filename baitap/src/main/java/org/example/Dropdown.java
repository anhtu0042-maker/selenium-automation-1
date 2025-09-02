package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Dropdown {
    @Test
    public void main() {
        // declaration and instantiation of objects/variables
//        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String baseURL = "https://demo.guru99.com/test/newtours/register.php";
        driver.get(baseURL);

        Select drpCountry = new Select(driver.findElement(By.name("country")));
        drpCountry.selectByVisibleText("ANTARCTICA");

        //Selecting Items in a Multiple SELECT elements
        driver.get("http://output.jsbin.com/osebed/2");
        Select fruits = new Select(driver.findElement(By.id("fruits")));
        fruits.selectByVisibleText("Orange");
        fruits.deselectByIndex(3);
        driver.close();
    }
}
