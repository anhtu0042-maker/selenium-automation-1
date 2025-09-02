package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Create_Order_saucedemo {
@Test
    public static void main() {
        // Set path ChromeDriver nếu cần (nếu chưa set system environment)
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // 1. Truy cập trang login
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // 2. Đăng nhập
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // 3. Thêm sản phẩm đầu tiên vào giỏ
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

            // 4. Vào giỏ hàng
            driver.findElement(By.className("shopping_cart_link")).click();

            // 5. Nhấn nút Checkout
            driver.findElement(By.id("checkout")).click();

            // 6. Nhập thông tin người dùng
            driver.findElement(By.id("first-name")).sendKeys("John");
            driver.findElement(By.id("last-name")).sendKeys("Doe");
            driver.findElement(By.id("postal-code")).sendKeys("700000");

            // 7. Nhấn Continue
            driver.findElement(By.id("continue")).click();

            // 8. Nhấn Finish để hoàn tất đơn hàng
            driver.findElement(By.id("finish")).click();

            // 9. In kết quả
            WebElement msg = driver.findElement(By.className("complete-header"));
            System.out.println("Kết quả đơn hàng: " + msg.getText());

        }
        catch (Exception e)// hiển thị thông báo lỗi
        {
           System.out.println("Có lỗi rồi không thể tạo đơn hàng");
        }
        finally
        {
            // Đóng trình duyệt
            driver.quit();
        }
    }
}
