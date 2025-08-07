package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class PimPage {
    WebDriver driver;

    By addButton = By.xpath("//button[text()=' Add ']");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveButton = By.xpath("//button[@type='submit']");

    By employeeListTab = By.xpath("//a[text()='Employee List']");

    public PimPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddEmployee() {
        driver.findElement(addButton).click();
    }

    public void addEmployee(String firstName, String lastName) throws InterruptedException {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(saveButton).click();
        Thread.sleep(2000); // Wait for redirect
    }

    public void goToEmployeeList() {
        driver.findElement(employeeListTab).click();
    }

    public void verifyEmployeeInList(String firstName) throws InterruptedException {
        Thread.sleep(3000); // Wait for table to load

        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-card']//div[@role='row']"));

        boolean found = false;
        for (WebElement row : rows) {
            if (row.getText().contains(firstName)) {
                System.out.println("Name Verified: " + firstName);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found: " + firstName);
        }
    }
}