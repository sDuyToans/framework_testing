package pageobjects;

import abstractcomponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent {

    WebDriver driver;

    public LandingPage(WebDriver driver){
        super(driver);
        // initialization
        this.driver = driver;
        PageFactory.initElements(driver, this); // so the annotation FindBy can be aware of driver to use
    }

//    WebElement userEmail = driver.findElement(By.id("userEmail"));

    // Page Factory -> instead of using WebElement userEmail = driver.findElement(By.id("userEmail"));
    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id = "userPassword")
    WebElement passwordEl;

    @FindBy(id = "login")
    WebElement submitBtn;

    @FindBy(css = "[class*='flyInOut']")
    WebElement errorMsg;

    public ProductCatalogue loginApplication(String email, String password){
        userEmail.sendKeys(email);
        passwordEl.sendKeys(password);
        submitBtn.click();
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        return productCatalogue;
    }

    public String getErrorMessage(){
        waitForElementToAppear(errorMsg);
        return errorMsg.getText();
    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/");
    }
}
