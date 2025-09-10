package tests;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;
import utils.DriverFactory;

public class OrangeHRMTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = DriverFactory.getDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.goToPIM();
        Thread.sleep(2000);

        PIMPage pimPage = new PIMPage(driver);
        String[][] employees = {{"nisarga", "anitha"}, {"vani", "shree"}, {"varu", "veera"}};

        for (String[] emp : employees) {
            pimPage.addEmployee(emp[0], emp[1]);
            Thread.sleep(2000);
        }

        for (String[] emp : employees) {
            pimPage.verifyEmployeeInList(emp[0]);
        }

        dashboardPage.logout();
        Thread.sleep(2000);

        DriverFactory.quitDriver();
    }
}
