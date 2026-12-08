package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Selenium_Topic_35_PopUp {
    WebDriver driver;
    @BeforeClass
    public void beforeClass() {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }
    @Test
    public void TC_01_NgoaiNgu24h() {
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
//        JavascriptExecutor js = (JavascriptExecutor) driver;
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
    @Test
    public void TC_02_NgoaiNgu24h_ExplicitWait() {
        driver.get("https://ngoaingu24h.vn/");
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
        By popupDangNhap = By.xpath("//h2[text()='Đăng nhập']/parent::div");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(popupDangNhap));
        driver.findElement(By.xpath("//button[contains(text(),'Đăng nhập')]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(popupDangNhap));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Đăng nhập' and @type='submit']")))
                .click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder=\"Tài khoản đăng nhập\"]/parent::div/following-sibling::div[@class='auth-error-msg']")));
        Assert.assertTrue(driver.findElement(By.xpath("//input[@placeholder=\"Tài khoản đăng nhập\"]/parent::div/following-sibling::div[@class='auth-error-msg']"))
                .isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//input[@placeholder=\"Mật khẩu\"]/parent::div/following-sibling::div[@class='auth-error-msg']"))
                .isDisplayed());
        driver.findElement(By.cssSelector("button.close-btn")).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(popupDangNhap));
    }
    // randam popup
    @Test
    public void TC_03_Fahasa_implicitlyWait() throws InterruptedException {
            driver.get("https://www.fahasa.com/");
            Thread.sleep(10000);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            By popupmkt = By.cssSelector("div.brz-popup2");
            if (!driver.findElements(popupmkt).isEmpty() && driver.findElements(popupmkt).get(0).isDisplayed()){
                System.out.println(driver.findElement(By.cssSelector("div.brz-popup2 picture img")).getDomAttribute("src"));
                //close
                driver.findElement(By.cssSelector("div.brz-popup2 div.brz-popup2__close ")).click();
                Assert.assertEquals(driver.findElements(popupmkt).size(),0);
            }
            // Reader'S Bank Series 6
            driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Reader'S Bank Series 6");
            driver.findElement(By.cssSelector("span.button-search")).click();
            Thread.sleep(5);
            Assert.assertEquals(driver.findElement(By.cssSelector("div.search-term-text")).getText(),
                            "Reader'S Bank Series 6 (9 kết quả)");
     }
     @Test
     public void TC_04_Fahasa_ExplicitWait() {
             driver.get("https://www.fahasa.com/");
             WebDriverWait wait = new WebDriverWait(
                     driver, Duration.ofSeconds(10)
             );
             By popup = By.cssSelector("div.brz-popup2");
             try {
                 wait.until(ExpectedConditions.visibilityOfElementLocated(popup));
                 System.out.println(driver.findElement(By.cssSelector("div.brz-popup2 picture img")).getDomAttribute("src"));
                 driver.findElement(By.cssSelector("div.brz-popup2 div.brz-popup2__close ")).click();
                 // wait cho popup da dc dong ( k con hien thi)
                 wait.until(ExpectedConditions.invisibilityOfElementLocated(popup));
             } catch (Exception e) {
                 System.out.println("Khong co popup");
             }
             driver.findElement(By.cssSelector("input#search_desktop")).sendKeys("Reader'S Bank Series 6");
             driver.findElement(By.cssSelector("span.button-search")).click();

             By result = By.cssSelector("div.search-term-text");
             Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(result)).getText(),"Reader'S Bank Series 6 (9 kết quả)");
      }
      @Test
      public void TC_05_VNK_EDU_implicitlyWait() throws InterruptedException {
            driver.get("https://vnk.edu.vn/");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // popup luon hien thi va co san trong element
            By popupmkt = By.cssSelector("div.popmake");
            if (driver.findElement(popupmkt).isDisplayed()) {
                driver.findElement(By.cssSelector("div.popmake button.popmake-close")).click();
                Thread.sleep(2000);
            }
            // popup k hien thi
            driver.findElement(By.xpath("//button[text()='Danh sách khóa học']")).click();
            String url = driver.getCurrentUrl();
            Assert.assertEquals(url,"https://vnk.edu.vn/lich-khai-giang/");
       }
       @Test
       public void TC_06_VNK_EDU_ExplicitWait() {
            driver.get("https://vnk.edu.vn/");
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
            By popupmkt = By.cssSelector("div.popmake");
            // cho cho popup visible
           try {
               wait.until(ExpectedConditions.visibilityOfElementLocated(popupmkt));
               driver.findElement(By.cssSelector("div.popmake button.popmake-close")).click();
               wait.until(ExpectedConditions.invisibilityOfElementLocated(popupmkt));
           } catch (Exception e) {System.out.println("Khong co popup");}
           driver.findElement(By.xpath("//button[text()='Danh sách khóa học']")).click();
           Assert.assertEquals(driver.getCurrentUrl(),"https://vnk.edu.vn/lich-khai-giang/");
        }
        @Test
        public void TC_07_tiki_implicitlyWait() throws InterruptedException {
            driver.get("https://tiki.vn/");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            By popupmkt = By.cssSelector("div#VIP_BUNDLE");
            // vi popup k co treong element neu tat nen can count
            if (!driver.findElements(popupmkt).isEmpty() && driver.findElements(popupmkt).get(0).isDisplayed()){
                //close
                driver.findElement(By.cssSelector("div#VIP_BUNDLE img[alt='close-icon']")).click();
                Thread.sleep(1000);
                Assert.assertEquals(driver.findElements(popupmkt).size(),0);
            }
            driver.findElement(By.cssSelector("input[data-view-id=\"main_search_form_input\"]")).sendKeys("son");
            driver.findElement(By.xpath("//button[contains(text(),\"Tìm kiếm\")]")).click();
            Thread.sleep(5000);
            Assert.assertTrue(driver.findElement(By.xpath("//div[@class='breadcrumb']/a/span[text()='Kết quả tìm kiếm \"son\"']"))
                    .isDisplayed());
        }
        @Test
        public void TC_08_tiki_ExplicitWait() {
            driver.get("https://tiki.vn/");
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
            By popupmkt = By.cssSelector("div#VIP_BUNDLE");
            By buttonSearch = By.xpath("//button[contains(text(),\"Tìm kiếm\")]");
            By resultBreadCrumb = By.xpath("//div[@class='breadcrumb']/a[2]/span");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(popupmkt));
                driver.findElement(By.cssSelector("div#VIP_BUNDLE img[alt='close-icon']")).click();
                wait.until(ExpectedConditions.invisibilityOfElementLocated(popupmkt));
                driver.findElement(By.cssSelector("input[data-view-id=\"main_search_form_input\"]")).sendKeys("son");
            } catch (Exception e) {
                driver.findElement(By.cssSelector("input[data-view-id=\"main_search_form_input\"]")).sendKeys("son");
            }
            wait.until(ExpectedConditions.elementToBeClickable(buttonSearch)).click();
            Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(resultBreadCrumb)).getText(),
                    "Kết quả tìm kiếm \"son\"");
         }
    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}