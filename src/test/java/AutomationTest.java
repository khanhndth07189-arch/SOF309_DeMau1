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
            driver.get("https://vitimex.com.vn/");

            WebElement nutDangNhap = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[1]/button")
            ));
            nutDangNhap.click();
            WebElement oSDT = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/div[4]/div/div[2]/div/label[1]/input")
            ));
            oSDT.sendKeys("0853119147");

            WebElement nutTiepTuc = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[4]/div/div[2]/div/button[1]")
            ));
            nutTiepTuc.click();

            WebElement manHinhOTP = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/div[4]/div/div[2]/div/h2")));
            assertTrue(manHinhOTP.isDisplayed(), "Khong nhap dc ma OPT nua");

            Thread.sleep(3000);
        }
        @AfterEach
        public void tearDown() {
            if (driver != null) {
                driver.quit();
        }
    }
}

