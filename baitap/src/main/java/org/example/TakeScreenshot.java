package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TakeScreenshot {

    @Test
    public void takeScreenshotTest() {
        // Setup ChromeDriver tự động
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            String baseURL = "https://demo.guru99.com/test/guru99home/";
            driver.get(baseURL);

            // Gọi hàm chụp màn hình
            takeScreenshot(driver);

        } catch (Exception e) {
            System.out.println("Có lỗi không thể tạo Screenshot: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    public static void takeScreenshot(WebDriver driver) {
        // Tạo tên file theo thời gian
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filename = "screenshot_" + timestamp + ".png";

        // Chụp ảnh màn hình
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Thư mục lưu
        String screenshotsDir = "D:/selenium_screenshots/";
        File destFile = new File(screenshotsDir + filename);

        try {
            // Tạo thư mục nếu chưa có
            File folder = new File(screenshotsDir);
            if (!folder.exists()) folder.mkdirs();

            // Lưu file ảnh
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Lỗi khi lưu screenshot: " + e.getMessage());
        }
    }
}