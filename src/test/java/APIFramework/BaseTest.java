package APIFramework;

import APIFramework.AuthManager;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setupAuthentication() {

        System.out.println("Starting API test suite");

        AuthManager.initializeToken();
    }
}