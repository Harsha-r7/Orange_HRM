package tests;

import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PimPage;

public class OrangeHRMTest {
    WebDriver driver;
    LoginPage login;
    DashboardPage dashboard;
    PimPage pim;

    @BeforeClass
    public void setup() {
    	WebDriverManager.chromedriver().setup(); // no need to set path
        driver = new ChromeDriver();
        driver.manage().window().maximize();;
        login = new LoginPage(driver);
        dashboard = new DashboardPage(driver);
        pim = new PimPage(driver);
    }

    @Test
    public void testFullWorkflow() throws InterruptedException {
        login.openLoginPage();
        Thread.sleep(2000);
        login.login("Admin", "admin123");

        Thread.sleep(3000);
        dashboard.goToPIM();

        String[][] employees = {
                {"Alice", "Smith"},
                {"Bob", "Brown"},
                {"Charlie", "Davis"},
                {"David", "Wilson"}
        };

        for (String[] emp : employees) {
            pim.clickAddEmployee();
            Thread.sleep(2000);
            pim.addEmployee(emp[0], emp[1]);
        }

        pim.goToEmployeeList();

        for (String[] emp : employees) {
            pim.verifyEmployeeInList(emp[0]);
        }

        dashboard.logout();
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }

}
