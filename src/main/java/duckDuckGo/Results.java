package duckDuckGo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static javax.swing.text.html.CSS.getAttribute;

public class Results {
    //Variable
    private final WebDriver driver;

    //Locators
    private final By ResultLink = null;
    //    constructor
    public Results(WebDriver driver) {
        this.driver = driver;
    }

    //    actions

    public void navigateToResultsPage(String searchText) {
        String updatedstring = searchText.replace(" ", "+");
        driver.navigate().to("https://duckduckgo.com/?q="+updatedstring+"&t=h_&ia=web");
    }
    public String getResultUrl(int resultNumber) {
       By resultLink =  By.xpath("(//a[@data-testid='result-title-a'])[" + resultNumber +"]");
        return driver.findElement(resultLink).getAttribute("href");

    }
    public String getResultText(int resultNumber) {
        By resultText=  By.xpath("(//a[@data-testid='result-title-a'])[" + resultNumber + "]");
        return driver.findElement(resultText).getText();

    }
}
