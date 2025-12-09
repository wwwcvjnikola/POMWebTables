package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.PracticeFormPage;
import Pages.Sidebar;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage(driver);
        sidebar = new Sidebar(driver);
        practiceFormPage = new PracticeFormPage(driver);
    }

    @Test
    public void test() {
        homePage.clickOnECardName("Forms");
        sidebar.clickOnSideButton("Practice Form");
        practiceFormPage.inputFirstName("Kevin");
        practiceFormPage.inputLastName("Malone");
        practiceFormPage.inputEmail("k.malone@mail.com");
        practiceFormPage.chooseAnyGender();
        practiceFormPage.inputAnyMobileNumber();
        practiceFormPage.inputAnyDateOfBirth();
    }
}
