package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class radiobuttonsandprintit {
    @Test
    public void main()
    {
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://demo.guru99.com/test/ajax.html");
        List<WebElement> elements =driver.findElements(By.name("name"));
        System.out.println("number of elements" + elements.size());
        for (int i=0;i<elements.size();i++)
        {
            System.out.println("Radio button text:" + elements.get(i).getAttribute("value"));
        }
        driver.close();
    }
}
