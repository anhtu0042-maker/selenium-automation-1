package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TakeScreenshotFULL {

    @Test
    public void takeFullScreenshotTest() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://demo.guru99.com/test/guru99home/");
            takeFullScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Lỗi khi chụp full screenshot: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    public static void takeFullScreenshot(WebDriver driver) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filename = "full_screenshot_" + timestamp + ".png";
        String screenshotsDir = "D:/selenium_screenshots/";

        try {
            // Tạo thư mục nếu chưa có
            File folder = new File(screenshotsDir);
            if (!folder.exists()) folder.mkdirs();

            // Dùng aShot để chụp toàn bộ trang
            Screenshot screenshot = new AShot()
                    .shootingStrategy(ShootingStrategies.viewportPasting(1000))
                    .takeScreenshot(driver);

            // Lưu ảnh
            ImageIO.write(screenshot.getImage(), "PNG", new File(screenshotsDir + filename));
            System.out.println("Full screenshot saved to: " + screenshotsDir + filename);

        } catch (IOException e) {
            System.out.println("Lỗi khi lưu ảnh: " + e.getMessage());
        }
    }
}