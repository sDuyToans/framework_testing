package TestComponents;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pageobjects.LandingPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {

    public static WebDriver driver;
    public static LandingPage landingPage;

    public static WebDriver initializeDriver() throws IOException {
        // properties class
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/GlobalData.properties");
        prop.load(fis);

        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");

        if (browserName.contains("chrome")) {
            ChromeOptions chromeOptions = new ChromeOptions();
            if (browserName.contains("headless")) {
                chromeOptions.addArguments("--headless"); // browser will not open up, the back end will still be ran
            }
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(chromeOptions);
//            driver.manage().window().setSize(new Dimension(1440, 900)); // run on full screen
        }else if (browserName.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browserName.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public List<HashMap<String, String>> mapDataToHashMap(String filePath) throws IOException {
        // read json to string
        String jsonContent = FileUtils.readFileToString(
                new File(System.getProperty("user.dir") + filePath), StandardCharsets.UTF_8
        );
        // String to HashMap Jackson Data binding
        ObjectMapper objectMapper = new ObjectMapper();
        List<HashMap<String, String>> data = objectMapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
        return data;
    }

    public String getScreenShot(String testScreenShotName, WebDriver driver) throws IOException {
        TakesScreenshot ts =  (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String filePath = System.getProperty("user.dir") + "//src//test//java//ScreenShot//" + testScreenShotName + ".png";
        File destination = new File(filePath);
        FileUtils.copyFile(source, destination);
        return filePath;
        // /Users/duytoan/selenium/framework/src/test/java/ScreenShot
    }

    @BeforeMethod(alwaysRun = true) // execute every time before touching any methods
    public static LandingPage launchApplication() throws IOException {
        driver = initializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod(alwaysRun = true)
    public static void closeDriver() {
        driver.close();
    }
}
