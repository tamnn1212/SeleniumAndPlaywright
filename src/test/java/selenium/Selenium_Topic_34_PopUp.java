package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Selenium_Topic_34_PopUp {
    WebDriver driver;
    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }
    @Test
    public void TC_01() {
        driver.get("https://ngoaingu24h.vn/");
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
        // 1. Popup co trong html ko ( Veryfi popup chua duoc hien thi)
        By popupDangNhap = By.xpath("//h2[text()='Đăng nhập']/parent::div");
        Assert.assertEquals(driver.findElements(popupDangNhap).size(),0);
        // Click
        driver.findElement(By.xpath("//button[contains(text(),'Đăng nhập')]")).click();
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(popupDangNhap));
        Assert.assertTrue(popup.isDisplayed());
        // Click btn dn
        popup.findElement(By.xpath("//button[text()='Đăng nhập' and @type='submit']")).click();
//        new WebDriverWait(driver,Duration.ofSeconds(1))
//                .until(ExpectedConditions.elementToBeClickable(
//                        driver.findElement(By.xpath("//button[text()='Đăng nhập' and @type='submit']"))
//                ));
//        driver.findElement(By.xpath("//button[text()='Đăng nhập' and @type='submit']")).click();
//        WebElement btn = driver.findElement(
//                By.xpath("//button[text()='Đăng nhập' and @type='submit']")
//        );
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        js.executeScript("arguments[0].click();", btn);
        Assert.assertTrue(driver.findElement(By.xpath("//input[@placeholder=\"Tài khoản đăng nhập\"]/parent::div/following-sibling::div[@class='auth-error-msg']"))
                .isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//input[@placeholder=\"Mật khẩu\"]/parent::div/following-sibling::div[@class='auth-error-msg']"))
                .isDisplayed());

        // Click dong popup
        driver.findElement(By.cssSelector("button.close-btn")).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(popupDangNhap));
        Assert.assertEquals(driver.findElements(popupDangNhap).size(),0);
    }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}