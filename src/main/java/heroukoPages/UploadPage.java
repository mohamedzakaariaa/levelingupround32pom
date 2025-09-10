package heroukoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadPage {
//variables
    private final WebDriver driver ;
    private final String uploadUrl = "https://herouko.com/upload";
//        locators
    private final By uploadButton = By.id("file-upload");
    private final By submitButton = By.id("file-submit");
//        constructor
    public UploadPage(WebDriver driver) {
        this.driver = driver;
    }
//        actions
    public void uploadFile(String filePath) {
        driver.findElement(uploadButton).sendKeys(filePath);
        driver.findElement(submitButton).click();
    }

}
