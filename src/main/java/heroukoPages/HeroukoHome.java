package heroukoPages;

import org.openqa.selenium.WebDriver;

public class HeroukoHome {
//    variables
    private  final String homeUrl = "http://the-internet.herokuapp.com/";
    private  final WebDriver driver;
//    locators


//    constructor
    public HeroukoHome(WebDriver driver) {
        this.driver = driver;
    };
//    actions
    public void navigateToHomePage(){
        driver.navigate().to(homeUrl);
    }


    public void navigateNextPage(String pageName){
        driver.navigate().to(homeUrl+pageName)
       ;
    }



}
