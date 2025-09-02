import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginTest1
{
    String URL_Login = "https://practicetestautomation.com/practice-test-login/";
    String URL_DoashBoard = "https://practicetestautomation.com/logged-in-successfully/";
    String User_Login = "username";
    String User_Pass = "password";
    String SubmitBtn = "submit";

    WebDriver driver;

    public void Login(String UserName, String Password){
        driver.findElement(By.id(User_Login)).sendKeys(UserName);
        driver.findElement(By.id(User_Pass)).sendKeys(Password);
        driver.findElement(By.id(SubmitBtn)).click();
    }

    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.get(URL_Login);
    }

    @Test (priority=3)
    //Login Success
    public void loginByAdmin_Success()
    {
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        Login("student","Password123");
        Assert.assertEquals(driver.getCurrentUrl(),URL_DoashBoard);
    }

    @Test (priority=1)
    //Login Failed by empty
    public void loginFailed_Empty()
    {
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        Login("","");
        Assert.assertEquals(driver.getCurrentUrl(),URL_Login);
    }

    @Test (priority=2)
    //Login Failed by wrong Username/Passwword
    public void loginFailed_WrongUsernameandPassword()
    {
        WebDriverManager.chromedriver().setup(); // Tự động tải ChromeDriver
        Login("sadsad","ddhhhh");
        Assert.assertEquals(driver.getCurrentUrl(),URL_Login);
    }

    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }
}

//@BeforeAll
//public static void setupClass()
//{
//    WebDriverManager.chromedriver().setup();
//}
//
//@BeforeEach
//public static void setupClass()
//{
//    driver = new ChromeDriver();
//}
//
//@AfterEach
//public void teardown()
//{
//    If (driver != null)
//    {
//        driver.quit();
//    }
//}