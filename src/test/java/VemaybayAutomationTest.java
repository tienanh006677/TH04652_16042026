import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class VemaybayAutomationTest {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testTimKiemVeMayBay() throws InterruptedException {
        driver.get("https://www.vietjetair.com/vi/ve-may-bay/bay-dang-cap-boss-gia-chi-eco-uu-dai-20-ngay-20-hang-thang/?utm_source=google-vj-sg&utm_medium=cpc&utm_campaign=pmax_singaporesunbird2025_ci_perfmax_0125intflt-sale20_promo-destn-sgp-skyboss-kv_sgpawo2024_cpa_ob&gad_source=1&gclid=Cj0KCQiAkoe9BhDYARIsAH85cDORe2krBlFPX0WLX2b8-jbIkCWMIKBWK8_gIojxLNRwUvz25GcCcnEaAk54EALw_wcB");

        WebElement inputDiemDi = driver.findElement(By.xpath("//input[@placeholder='Where from?']"));
        inputDiemDi.clear();
        inputDiemDi.sendKeys("Hà Nội");
        Thread.sleep(1000);


        WebElement inputDiemDen = driver.findElement(By.xpath("//input[@placeholder='Where to?']"));
        inputDiemDen.sendKeys("Đà Nẵng");
        Thread.sleep(1000);


        WebElement btnSearch = driver.findElement(By.xpath("//button[contains(., 'Search')]"));
        btnSearch.click();


        Thread.sleep(3000);
        boolean isResultDisplayed = driver.findElements(By.xpath("//div[contains(text(),'flights')]")).size() > 0;

        if(isResultDisplayed) {
            System.out.println("Test thành công: Đã tìm thấy kết quả!");
        } else {
            System.out.println("Test thất bại hoặc không có chuyến bay.");
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}