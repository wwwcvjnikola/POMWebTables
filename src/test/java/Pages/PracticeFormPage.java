package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Random;

public class PracticeFormPage {

    WebDriver driver;

    WebElement firstNameField;
    WebElement lastNameField;
    WebElement emailField;
    WebElement genderRadioButton;
    WebElement mobileNumberField;
    WebElement dateOfBirth;
    WebElement dateMonth;
    WebElement dateYear;
    WebElement dateDay;
    WebElement subjectsField;
    WebElement hobbiesCheckbox;
    WebElement pictureButton;
    WebElement currentAddressField;
    WebElement stateDropdown;
    WebElement cityDropdown;

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public List<WebElement> getGenderRadioButton() {
        return driver.findElements(By.cssSelector("input[name='gender']"));
    }

    public WebElement getMobileNumberField() {
        return driver.findElement(By.id("userNumber"));
    }

    public WebElement getDateOfBirth() {
        return driver.findElement(By.id("dateOfBirthInput"));
    }

    public WebElement getDateMonth() {
        return driver.findElement(By.className("react-datepicker__month-select"));
    }

    public WebElement getDateYear() {
        return driver.findElement(By.className("react-datepicker__year-select"));
    }

    public List<WebElement> getDateDay() {
        return driver.findElements(By.cssSelector("div[class^='react-datepicker__day react-datepicker__day--']"));
    }


    public WebElement getSubjectsField() {
        return subjectsField;
    }

    public WebElement getHobbiesCheckbox() {
        return hobbiesCheckbox;
    }

    public WebElement getPictureButton() {
        return pictureButton;
    }

    public WebElement getCurrentAddressField() {
        return currentAddressField;
    }

    public WebElement getStateDropdown() {
        return stateDropdown;
    }

    public WebElement getCityDropdown() {
        return cityDropdown;
    }

    //--------------------------

    public void chooseAnyGender() {
        Random random = new Random();
        int number = random.nextInt(0, 3);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getGenderRadioButton().get(number));
    }

    public void inputFirstName(String firstName) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }

    public void inputLastName(String lastName) {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }

    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    public void inputAnyMobileNumber() {
        Random random = new Random();
        String number = null;
        for (int i = 0; i < 11; i++) {
            number = String.valueOf(random.nextInt());
        }
        getMobileNumberField().clear();
        getMobileNumberField().sendKeys(number);
    }

    public void inputAnyDateOfBirth() {
        getDateOfBirth().click();
        Select selectMonth = new Select(getDateMonth());
        Random random = new Random();
        selectMonth.selectByValue(String.valueOf(random.nextInt(0,12)));
        Select selectYear = new Select(getDateYear());
        selectYear.selectByVisibleText(String.valueOf(random.nextInt(1970,2006)));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getDateDay().get(random.nextInt(0, getDateDay().size())));
    }
}
