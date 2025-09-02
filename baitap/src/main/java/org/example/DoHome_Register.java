package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DoHome_Register {
    String URL_Register = "https://dohome-dev.hcm1.smartosc.com/en/customer/account/create/";
    String SubmitBtn = "Create New Account";

    WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(URL_Register);
    }


    @Test
    //Register success
    public  void RegisterSuccess() throws InterruptedException {
        driver.findElement(By.id("firstname")).sendKeys("Kenny1");
        driver.findElement(By.id("lastname")).sendKeys("Nguyen1");
        driver.findElement(By.id("email_address")).sendKeys("tuna3_dohome_1@yopmail.com");
        driver.findElement(By.id("password")).sendKeys("Admin@135");
        driver.findElement(By.id("password-confirmation")).sendKeys("password-confirmation");
        driver.findElement(By.id("mobile")).sendKeys("0912345678");

        //Radio Option select male/female
//        driver.findElement(By.id("female")).click();
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("dob")).sendKeys("01/01/1980");

        //Select checkbox
        driver.findElement(By.xpath("//*[@id=\"form-validate\"]/fieldset[2]/div[7]/label/span/a")).click();




    }


//    @AfterMethod
//    public void tearDown()
//    {
//        driver.quit();
//    }
}
