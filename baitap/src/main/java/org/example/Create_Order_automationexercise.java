package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Create_Order_automationexercise
{
    @Test
    public static void main() throws InterruptedException {
        // Set path ChromeDriver nếu cần (nếu chưa set system environment)
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // 1. Truy cập trang chủ
            driver.get("https://automationexercise.com/");
            driver.manage().window().maximize();

            // 2. Nhấn vào "Signup / Login"
            driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();

            // 3. Đăng nhập
            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("anhtu0042@gmail.com");
            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Mbiz@135");
            driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

            // 4. Quay về trang chủ nếu chưa tự chuyển
            driver.findElement(By.xpath("//a[contains(text(),'Home')]")).click();

            // 5. Thêm sản phẩm đầu tiên vào giỏ
            driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[2]/div/div[1]/div[1]/a")).click();
            Thread.sleep(2000); // đợi popup hiện

            // 6. Nhấn nút "View Cart"
            driver.findElement(By.xpath("//*[@id=\"cartModal\"]/div/div/div[2]/p[2]/a/u")).click();

            // 7. Nhấn "Proceed To Checkout"
            driver.findElement(By.xpath("//*[@id=\"do_action\"]/div[1]/div/div/a")).click();

            // 8. Nhấn "Place Order"
            driver.findElement(By.xpath("//*[@id=\"cart_items\"]/div/div[7]/a")).click();

            // 9. Nhập thông tin thanh toán (giả lập)
            driver.findElement(By.name("name_on_card")).sendKeys("Automation Test");
            driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
            driver.findElement(By.name("cvc")).sendKeys("123");
            driver.findElement(By.name("expiry_month")).sendKeys("12");
            driver.findElement(By.name("expiry_year")).sendKeys("2025");

            // 10. Nhấn "Pay and Confirm Order"
            driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();

            // 11. In kết quả
            WebElement result = driver.findElement(By.xpath("//p[contains(text(),'Your order has been placed successfully!')]"));
            System.out.println("✅ Kết quả: " + result.getText());
        }
        catch (Exception e)// hiển thị thông báo lỗi
            {
                System.out.println("Có lỗi rồi không thể tạo đơn hàng");
            }

        finally
        {
            Thread.sleep(3000); // cho xem kết quả trước khi đóng
            driver.quit();
        }
    }
}
