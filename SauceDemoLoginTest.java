package Testing.Swaglab_website_testing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SauceDemoLoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        // Set edgedriver path
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\Anuj Namdas\\eclipse-Automation_testing\\Swaglab_website_testing\\Edgedriver\\msedgedriver.exe");

        // Launch edge Browser
    
        driver = new EdgeDriver();

        // Open SauceDemo Website
        driver.get("https://www.saucedemo.com/");

        // Maximize browser
        driver.manage().window().maximize();
    }

    // Positive Test Case
    @Test(priority = 1)
    public void validLoginTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        String currentURL = driver.getCurrentUrl();

        Assert.assertTrue(currentURL.contains("inventory"));

        System.out.println("Valid Login Test Passed");
    }

    // Negative Test Case - Invalid Password
    @Test(priority = 2)
    public void invalidLoginTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
                .click();

        WebElement errorMessage =
                driver.findElement(By.xpath("//h3[@data-test='error']"));

        Assert.assertTrue(errorMessage.getText()
                .contains("Username and password do not match"));

        System.out.println("Invalid Login Test Passed");
    }

    // Negative Test Case - Empty Username
    @Test(priority = 3)
    public void emptyUsernameTest() {

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        WebElement errorMessage =
                driver.findElement(By.xpath("//h3[@data-test='error']"));

        Assert.assertTrue(errorMessage.getText()
                .contains("Username is required"));

        System.out.println("Empty Username Test Passed");
    }

    // Negative Test Case - Empty Password
    @Test(priority = 4)
    public void emptyPasswordTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("login-button"))
                .click();

        WebElement errorMessage =
                driver.findElement(By.xpath("//h3[@data-test='error']"));

        Assert.assertTrue(errorMessage.getText()
                .contains("Password is required"));

        System.out.println("Empty Password Test Passed");
    }

    @AfterMethod
    public void tearDown() {

        // Close Browser
        driver.quit();
    }
}