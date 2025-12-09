package Base;

import Pages.HomePage;
import Pages.PracticeFormPage;
import Pages.Sidebar;
import Pages.WebTablesPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTest {

    public WebDriver driver;

    public HomePage homePage;
    public Sidebar sidebar;
    public WebTablesPage webTablesPage;
    public PracticeFormPage practiceFormPage;

    public ExcelReader excelReader;

    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        excelReader = new ExcelReader("C:\\Users\\Katarina\\IdeaProjects\\POMWebTables\\WebTablesData.xlsx");
    }

    @AfterClass
    public void tearDown() {
//        driver.quit();
    }

    // Scroll metoda koju posle mozemo da upotrebimo!!!
    // pisemo je u BasetTest jer ce nam biti potrebno mozda za primenu na vise testova
    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", element);
    }

    // Metoda za proveru da li je neki element prikazan
    // Da bi nam prosao test
    public boolean isDisplayed(WebElement element) {
        boolean elementIsDisplayed = false;
        try {
            elementIsDisplayed = element.isDisplayed();
        } catch (Exception e) {

        }
        return elementIsDisplayed;
    }



}
