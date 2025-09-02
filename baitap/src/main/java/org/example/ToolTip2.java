package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ToolTip2 {
    @Test
    //JQuery Plugin
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://demo.guru99.com/test/tooltip.html";
        driver.get(baseURL);

        String expectedTooltip = "What's new in 3.2";
        WebElement download = driver.findElement(By.xpath("//*[@id=\"download_now\"]"));
        Actions builder = new Actions(driver);

        builder.clickAndHold().moveToElement(download);
        builder.moveToElement(download).build().perform();

        WebElement toolTipElement =driver.findElement(By.xpath("//*[@id=\"demo_content\"]/div/div/div/a"));
        String actualTooltip = toolTipElement.getText();

        System.out.println("Actual Title of Tool Tip  " + actualTooltip);
        if(actualTooltip.equals(expectedTooltip))

        {
            System.out.println("Test Case Passed");
        }
        driver.close();
    }
}
