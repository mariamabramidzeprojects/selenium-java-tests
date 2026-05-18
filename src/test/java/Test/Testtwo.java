package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Testtwo {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {driver = new ChromeDriver();}

    @Test
    public void runTest() {
        driver.get("https://automationexercise.com");
        driver.manage().window().maximize();
        WebElement loginBtn = driver.findElement(By.cssSelector("a[href='/login']"));
        loginBtn.click();
        WebElement signInTxt = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
        String actualText =signInTxt.getText();
        Assert.assertEquals(actualText, "New User Signup!");
        WebElement signInName = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
        WebElement signInEmail = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        WebElement signInBtn = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
        signInName.sendKeys("Mariam");
        signInEmail.sendKeys("mariamabramidze2004@gmail.com");
        signInBtn.click();

    }

    @AfterMethod
    public void finish(){
        driver.quit();
    }
}
