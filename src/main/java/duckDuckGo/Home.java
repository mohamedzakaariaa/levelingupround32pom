package duckDuckGo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Home {
   //Variable
    private final WebDriver driver;
private final String pageUrl = "https://duckduckgo.com/";

    //Locators
    private final By searchInput = By.xpath("//input[@id='searchbox_input']");
    private final By logo = By.xpath("//div[contains(@class,'Desktop')]//img");


//    constructor
    public Home(WebDriver driver) {
        this.driver = driver;
    };
//    actions
    public void navigateToHomePage(){
        driver.get(pageUrl);
    }
    public void setSearchInput(String text){
        driver.findElement(searchInput).sendKeys(text, Keys.ENTER);
    }

    public boolean logoIsDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

}
