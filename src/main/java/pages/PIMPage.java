package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PIMPage {
    WebDriver driver;

    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");
    By employeeListBtn = By.xpath("//a[text()='Employee List']");
    By employeeNames = By.xpath("//div[@role='row']//div[3]");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addEmployee(String firstName, String lastName) throws InterruptedException {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	Thread.sleep(5000);
        driver.findElement(addEmployeeBtn).click();
        Thread.sleep(2000);
        driver.findElement(firstNameField).sendKeys(firstName);
        Thread.sleep(2000);
        driver.findElement(lastNameField).sendKeys(lastName);
        Thread.sleep(2000);
        driver.findElement(saveBtn).click();
    }

    public void verifyEmployeeInList(String name) throws InterruptedException {
    	Thread.sleep(5000);
        driver.findElement(employeeListBtn).click();

        List<WebElement> employees = driver.findElements(employeeNames);
        boolean found = false;
        
        for (WebElement emp : employees) {
        	Thread.sleep(2000);
            if (emp.getText().equalsIgnoreCase(name)) {
                System.out.println("Name Verified: " + name);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Name Not Found: " + name);
        }
    }
}
