package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class DynamicTable1 {
    @Test
    //Fetch number of rows and columns from Dynamic WebTable
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://demo.guru99.com/test/web-table-element.php";
        driver.get(baseURL);

        //No.of column
        List <WebElement> col = driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/thead/tr/th"));
        System.out.println("No of cols are: " + col.size());

        //No.of rows
        List <WebElement> rows = driver.findElements(By.xpath(".//*[@id='leftcontainer']/table/tbody/tr/td[1]"));
        System.out.println("No of rows are: " + rows.size());

        driver.close();
    }
}
