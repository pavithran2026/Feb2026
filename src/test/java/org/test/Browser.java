package org.test;

import org.POM.LoginPageWebelements;
import org.base.BaseClass;

public class Browser extends BaseClass {



	public static void main(String[] args) throws Exception {

        browserLaunch();
        maximize();
       loadURL("https://adactinhotelapp.com/index.php");
        
        LoginPageWebelements l = new LoginPageWebelements();
        sendKeysvalues(l.getLoginusername(),"pavithranselvam");
        sendKeysvalues(l.getLoginpassword(), "pavi@123");
        //Thread.sleep(3000);
        waitForElement(l.getLoginbtn());
        clickElement(l.getLoginbtn());     
       
        
//        loadURL("https://www.amazon.in");
//        Thread.sleep(2000);
//        takeScreenshot(driver,"homepage");
//        Thread.sleep(2000);
//        //driver.quit();
//        WebElement SearchKey = driver.findElement(By.id("twotabsearchtextbox"));
//        sendKeys(SearchKey, "Laptop bag");
//        WebElement SearchBtn = driver.findElement(By.id("nav-search-submit-button"));
//        clickElement(SearchBtn);
//		WebElement Bag = driver.findElement(By.xpath("(//span[text()='HP 330 15.6-inch Laptop Backpack/Trolley Pass-Through; Padded Back Panel; Padded air mesh Panel/Hand wash and air Dry/1 Year Limited Warranty (793A7AA)'])[1]"));
//        clickElement(Bag);
//        getCurrentWindowId();
//        getAllWindowIds();
//        switchToChildWindow();
//        driver.findElement(By.id("add-to-cart-button")).click();
        //driver.switchTo().window(parentWindow);
        //driver.findElement(By.xpath("//span[text()='Safari Omega spacious/large laptop backpack with Raincover, college bag, travel bag for men and women, Black, 30 Litre']")).click();
        
    }

}
