package heroukoTests;

import heroukoPages.CheckBoxPage;
import heroukoPages.HeroukoHome;
import heroukoPages.UploadPage;
import heroukoPages.UploadedPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class HeroukoTests {
    private WebDriver driver;
    private HeroukoHome heroukoHome;
private CheckBoxPage checkBoxPage;
private UploadPage uploadPage;
private UploadedPage uploadedPage;
    /**
     * Open Google Chrome
     * Navigate to [http://the-internet.herokuapp.com/checkboxes]
     * Check Checkbox 1
     * Assert that both Checkboxes are checked
     * Close Google Chrome
     */
    @Test
    public void checkBoxTest() {
        heroukoHome.navigateNextPage("checkboxes");
        checkBoxPage.checkBox(1);
        Assert.assertTrue(checkBoxPage.isCheckBoxSelected(1) && checkBoxPage.isCheckBoxSelected(2), "One of the checkboxes is not selected");

    }

    /**
     * Open Google Chrome
     * Navigate to [http://the-internet.herokuapp.com/upload]
     * Upload a small image file
     * Assert that the file was uploaded successfully
     * Close Google Chrome
      */
@Test
    public void uploadFileTest() {
        heroukoHome.navigateNextPage("upload");
        // Implement file upload test here
    File file = new File("C:/Users/mzzzz/Downloads/softwareQualityEngineer.pdf");
//
    uploadPage.uploadFile(file.getAbsolutePath());
    Assert.assertTrue(uploadedPage.isFileUploaded(), "The file was not uploaded successfully");



    }
    @BeforeMethod
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        heroukoHome = new HeroukoHome(driver);
        checkBoxPage = new CheckBoxPage(driver);
        uploadPage = new UploadPage(driver);
uploadedPage = new UploadedPage(driver);


    }
    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
