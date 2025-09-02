package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LG_CreateOrder {
    @Test
    public void main()
    {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://gp1qa.lg.com/sg/tvs-soundbars/all-tvs-soundbars/?ec_model_status_code=ACTIVE&sortCriteria=%40ec_stock_status+ascending%2C%40ec_model_release_date+descending";
        driver.get(baseURL);

        driver.findElement(By.xpath("//*[@id=\"resultTarget\"]/ul/li[1]/div/div[2]/div[3]/button")).click();


        String CheckoutURL = "https://gp1qa.lg.com/sg/tvs-soundbars/4k-uhd-tvs/65ur7550psc/buy/";
        driver.get(CheckoutURL);
    }

}
