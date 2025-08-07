package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DashboardPage {
    WebDriver driver;
    By pimMenu = By.xpath("//span[text()='PIM']");
    By logoutDropdown = By.className("oxd-userdropdown-img");
    By logoutLink = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToPIM() {
        Actions actions = new Actions(driver);
        WebElement pim = driver.findElement(pimMenu);
        actions.moveToElement(pim).click().build().perform();
    }

    public void logout() {
        driver.findElement(logoutDropdown).click();
        driver.findElement(logoutLink).click();
    }
}
