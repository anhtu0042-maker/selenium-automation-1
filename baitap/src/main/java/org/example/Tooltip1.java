package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Tooltip1 {
    @Test
    //HTML ‘title’ Attribute
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://demo.guru99.com/test/social-icon.html";
        driver.get(baseURL);

        String expectedTooltip = "Github";

        //Find the Github icon at the top right of the header
        WebElement github = driver.findElement(By.xpath("//*[@id=\"page\"]/div[2]/div/a[4]"));

        //get the value of the "title" attribute of the github icon
        String actualTooltip = github.getAttribute("title");

        //Assert the tooltip's value is as expected
        System.out.println("Actual Title of Tool Tip" + actualTooltip);
        if(actualTooltip.equals(expectedTooltip))
        {
            System.out.println("Test Case Passed");
        }
        driver.close();

    }
}
