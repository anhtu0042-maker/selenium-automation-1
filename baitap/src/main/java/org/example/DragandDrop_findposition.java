package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DragandDrop_findposition {
    @Test
    //Scenario 2: BANK element is dragged and dropped on the specific cell by DragAndDropBy method.
    public void main() {
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String baseURL = "http://demo.guru99.com/test/drag_drop.html";
        driver.get(baseURL);

        //Element(BANK) which need to drag.
        WebElement From = driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));

//        //Cách 1: không biết toạ độ
//        // Element cần thả vào (ô "Account")
//        WebElement to = driver.findElement(By.xpath("//*[@id='bank']/li"));
//
//        // Lấy tọa độ (location) của 2 element
//        Point fromLocation = From.getLocation();
//        Point toLocation = to.getLocation();
//
//        // Tính toán offset giữa hai tọa độ
//        int offsetX = toLocation.getX() - fromLocation.getX();
//        int offsetY = toLocation.getY() - fromLocation.getY();
//
//        System.out.println("OffsetX: " + offsetX + ", OffsetY: " + offsetY);
//
//        // Kéo và thả bằng offset
//        Actions act = new Actions(driver);
//        act.clickAndHold(From).moveByOffset(offsetX, offsetY).release().build().perform();


        //Cách 2: biết cụ thể toạ độ
        // Offset chính xác tới vị trí "Account" bên trái cột Debit
        int offsetX = -387;
        int offsetY = 206;

        // Thực hiện kéo thả theo pixel
        Actions act = new Actions(driver);
        act.clickAndHold(From).moveByOffset(offsetX, offsetY).release().build().perform();

        //Đóng trình duệt
        driver.quit();
    }
}
