package org.test;

import org.POM.LoginPageWebelements;
import org.base.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNG extends BaseClass {


    @BeforeClass
    private void precondtion() {
        browserLaunch();
        maximize();
    }

    @Parameters({"xmlurl", "xmluserid", "xmlpassword"})
    @Test
    private void Launchurl(String url, String userid, String password) throws InterruptedException {
        
    	LoginPageWebelements loginPage = new LoginPageWebelements();
        loadURL(url);
        Thread.sleep(3000);
        sendKeysvalues(loginPage.getLoginusername(), userid);
        sendKeysvalues(loginPage.getLoginpassword(), password);
        clickElement(loginPage.getLoginbtn());
    }

    @AfterClass
    private void Postcondtion() {
        //closeTheBrwoser();
    }
}
