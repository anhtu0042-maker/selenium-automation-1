package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Image {
    @Test
    public void main() throws InterruptedException {
        // declaration and instantiation of objects/variables
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String baseURL = "https://www.facebook.com/login/identify?ctx=recover";
        driver.get(baseURL);

        driver.findElement(By.cssSelector("#content > div > div._9ol3 > div > div:nth-child(1) > div > div.x78zum5.x1qughib.xh8yej3.xds687c.x17qophe.x13vifvy.x10l6tqk.xzkaem6 > div.x6s0dn4.x78zum5.x1iyjqo2.x1n2onr6 > div > div.x6s0dn4.x78zum5.x1s65kcs.x1hc1fzr.xhb22t3.x6o7n8i.xcj1dhv.xh8yej3.xl8ke66 > div > svg > path")).click();

        //verify that we are now back on Facebook's homepage
        if(driver.getTitle().equals("Facebook - log in or sign up"))
        {
            System.out.println("We are back at Facebook's homepage");
        }
        else
        {
            System.out.println("We are NOT in Facebook's homepage");
        }
        driver.close();
    }
}
