package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class PopUp2 {
    public static void main(String[] args) throws InterruptedException {
        // declaration and instantiation of objects/variables
        System.setProperty("webdriver.chrome.driver", "D:\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Alert Message handling
        String baseURL = "https://demo.guru99.com/popup.php";
        driver.get(baseURL);

        //Open new window
        driver.findElement(By.xpath("/html/body/p[1]")).click();

        //Switching to window
        String MainWindow =driver.getWindowHandle();

        //To handle all new opened window
        Set<String> s1=driver.getWindowHandles();
        Iterator<String> i1=s1.iterator();

        while (i1.hasNext())
        {
            String ChildWindow = i1.next();

            if (!MainWindow.equalsIgnoreCase(ChildWindow))
            {
                // Switching to Child window
                driver.switchTo().window(ChildWindow);
                driver.findElement(By.name("emailid")).sendKeys("gaurav.3n@gmail.com");
                driver.findElement(By.name("btnLogin")).click();
                driver.close();
            }
        }
        // Switching to Parent window i.e Main Window.
        driver.switchTo().window(MainWindow);
        driver.quit();
    }
}
