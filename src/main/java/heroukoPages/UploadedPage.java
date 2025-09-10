package heroukoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadedPage {
//variables
    private final WebDriver driver ;
//    locators
    private final By uploadedMessage = By.tagName("h3");
//    constructor
    public UploadedPage(WebDriver driver) {
        this.driver = driver;
    }
// Actions
    public Boolean isFileUploaded(){

        return driver.findElement(uploadedMessage).getText().equals("File Uploaded!");
    }



}



