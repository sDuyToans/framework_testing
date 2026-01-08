package pageobjects;

import abstractcomponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[placeholder='Select Country']")
    WebElement selectCountry;

    @FindBy(css = ".action__submit")
    WebElement buttonSubmit;

    @FindBy(xpath = "//button[contains(@class, 'ta-item')][2]")
    WebElement selectIndia;

    public void selectCountry() {
        Actions action = new Actions(driver);
        action.sendKeys(selectCountry, "india").build().perform();
        waitForElementToAppear(By.cssSelector(".ta-results"));
        selectIndia.click();
    }

    public ConfirmationPage submitOrder(){
        buttonSubmit.click();
        return new ConfirmationPage(this.driver);
    }
}
