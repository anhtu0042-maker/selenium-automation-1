package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class example1 {
    @Test
    public void main()
    {
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver =new ChromeDriver();
        String baseURL = "http://demo.guru99.com/test/newtours/";
        String Title = "Welcome: Mercury Tours";
        String ActualTitle = "";
        driver.get(baseURL);
        ActualTitle = driver.getTitle();
        if (ActualTitle.contentEquals(Title))
        {
            System.out.println("Test Passed");
        } else
        {
            System.out.println("Test Failed");
        }
        driver.close();
    }
}
