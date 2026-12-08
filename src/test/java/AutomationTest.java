import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AutomationTest {

     private WebDriver driver;
        private WebDriverWait wait;
        @BeforeEach
        public void setUp() {
            java.util.logging.Logger.getLogger("org.openqa.selenium").setLevel(java.util.logging.Level.SEVERE);
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }
        @Test
        public void testDangKyVaDangNhap() throws InterruptedException {
         // 1. Mo trang vitimex
            driver.get("https://vitimex.com.vn/");

         // 2. Bam nut Dang nhap tren web
            WebElement nutDangNhap = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[1]/button")
            ));
            nutDangNhap.click();
         // 2. Nhap so dien thoai
            WebElement oSDT = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/div[4]/div/div[2]/div/label[1]/input")
            ));
            oSDT.sendKeys("0853119147");

         // 4. Bam nut TIEP TUC
            WebElement nutTiepTuc = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[4]/div/div[2]/div/button[1]")
            ));
            nutTiepTuc.click();

         // 5. Kiem tra man hinh "NHAP MA XAC NHAN" (SMS OTP) da hien thi
         // (Dung lai o buoc nay vi web yeu cau nhap ma OTP SMS that tu dien thoai)
            WebElement manHinhOTP = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/div[4]/div/div[2]/div/h2")));
            assertTrue(manHinhOTP.isDisplayed(), "Khong hien thi man hinh nhap ma OTP!");

            // Dung  giay de nhin thay ket qua truoc khi dong trinh duyet
            Thread.sleep(3000);
        }
        @AfterEach
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }
}

