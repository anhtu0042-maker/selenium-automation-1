package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHover {

    @Test
    public void testHoverMouse() throws InterruptedException{
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();
            driver.get("https://coderbyte.com/");

            // Chờ trang load hoàn toàn (nếu cần)
            Thread.sleep(3000);

            // Tìm element "Challenges" trên thanh menu
            WebElement challengesMenu = driver.findElement(By.xpath("//*[@id=\"consumer\"]/div[1]/div/button"));

            // Khởi tạo Actions để hover chuột
            Actions actions = new Actions(driver);
            actions.moveToElement(challengesMenu).perform();

            // In ra thông báo kiểm tra
            System.out.println("Đã hover vào menu Challenges!");

            // Optional: thêm sleep để thấy rõ hover
            Thread.sleep(2000);


            driver.quit();

    }
}