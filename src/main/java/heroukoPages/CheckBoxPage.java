package heroukoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckBoxPage {
//variables
protected WebDriver driver;
    private final String checkBoxUrl = "https://herouko.com/checkbox";
//    locators
    private   By checkBox =null;
//    constructor
    public CheckBoxPage(WebDriver driver) {
        this.driver = driver;
    }

//Actions
    public  void checkBox(int i) {
         checkBox = By.xpath("(//input[@type='checkbox'])["+i+"]");;
        driver.findElement(checkBox).click();

    }
    public Boolean isCheckBoxSelected(int i){
        checkBox = By.xpath("(//input[@type='checkbox'])["+i+"]");
        return driver.findElement(checkBox).isSelected();
    }
}
