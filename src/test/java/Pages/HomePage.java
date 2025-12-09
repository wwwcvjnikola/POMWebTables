package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage {

    WebDriver driver;

    List<WebElement> elements;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getElements() {
        return driver.findElements(By.className("card-body")); // posto svi elementi imaju isti class
    }

    //*********************************************************

    public void clickOnECardName(String cardName) {
        for (int i=0; i< getElements().size(); i++) {
            if (getElements().get(i).getText().equals(cardName)) {
                getElements().get(i).click();
                break;
            }
        }
    }


}
