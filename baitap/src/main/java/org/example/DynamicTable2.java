package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DynamicTable2 {
    @Test
    //Fetch cell value of a particular row and column of the Dynamic Table
    public void main() {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String baseURL = "https://demo.guru99.com/test/web-table-element.php";
        driver.get(baseURL);

        WebElement baseTable = driver.findElement(By.tagName("table"));

        //To find third row of table
        WebElement tablerow= baseTable.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[3]"));
        String rowtext = tablerow.getText();
        System.out.println("Third row of table: " + rowtext);

        //To get 3rd row's 2nd column data
        WebElement cellneed =tablerow.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[3]/td[2]"));
        String valueInned = cellneed.getText();
        System.out.println("Cell value is: " + valueInned);

        driver.close();
    }
}
