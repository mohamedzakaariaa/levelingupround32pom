package duckDuckGoTests;

import duckDuckGo.Home;
import duckDuckGo.Results;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DuckTests {

    private  WebDriver driver;
    private Home home;
    private Results results ;
    /**
     *Open Google Chrome
     * Navigate to homePage
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
//    test1
    @Test
    public void titleTest(){
        home.navigateToHomePage();
        Assert.assertEquals(driver.getTitle(),"Google","Titles do not match");
    }

    /**
     * Open Google Chrome
     * Navigate to homePage
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
//    test 2
@Test
public void logoIsDisplayedTest(){
    home.navigateToHomePage();
    Assert.assertTrue(home.logoIsDisplayed(),"Logo is not displayed");
}

    /**
     * Open Google Chrome
     * Navigate to homePage
     * Search for [Selenium WebDriver]
     * go to results
     * Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
     * Close Google Chrome
     */
//    test 3
    @Test
    public void firstResultUrlTest(){
        String searchText = "Selenium WebDriver";
        results.navigateToResultsPage(searchText);
        Assert.assertEquals(results.getResultUrl(1),"https://www.selenium.dev/documentation/webdriver/","Links do not match");

    }

   /**
    *Open Mozilla Firefox
    * Search for [TestNG]
    * Assert that the text of the fourth result is [TestNG Tutorial]
    * Close Mozilla Firefox

    */
//test 4
@Test(groups = "setupFirefox")
public void fourthResultTextTest(){
    String searchText = "TestNG";
    results.navigateToResultsPage(searchText);
    Assert.assertEquals(results.getResultText(4),"TestNG Tutorial","Texts do not match");
}


@BeforeGroups("setupFirefox")
public void setupFirefox(){
    FirefoxOptions options = new FirefoxOptions();
    driver = new FirefoxDriver(options);
    options.setImplicitWaitTimeout(Duration.ofSeconds(10));
    home = new Home(driver);
    results = new Results(driver);
}
    @BeforeMethod(onlyForGroups = "!setupFirefox")
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        options.setImplicitWaitTimeout(Duration.ofSeconds(10));
        home = new Home(driver);
        results = new Results(driver);
    }
    @AfterMethod
    public void tearDown(){
         driver.quit();
    }


}
