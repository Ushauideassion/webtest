package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Constants.URLs;

public class GrandOmanPage {

    WebDriver driver;

    // Locators
    private By aboutUsLink = By.xpath("//a[contains(@href,'about-us')]");
    private By businessVerticalsLink = By.xpath("//a[contains(@href,'business-verticals')]");
    private By groupEntitiesLink = By.xpath("//a[contains(@href,'group-entities')]");
    private By careersLink = By.xpath("//a[contains(@href,'careers')]");
    private By contactUsLink = By.xpath("//a[contains(@href,'contact-us')]");

    // Constructor
    public GrandOmanPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void goToAboutUs() {
        driver.get(URLs.GRAND_OMAN);

        driver.findElement(aboutUsLink).click();
    }

    public void goToBusinessVerticals() {
        driver.findElement(businessVerticalsLink).click();
    }

    public void goToGroupEntities() {
        driver.findElement(groupEntitiesLink).click();
    }

    public void goToCareers() {
        driver.findElement(careersLink).click();
    }

    public void goToContactUs() {
        driver.findElement(contactUsLink).click();
    }

    public String getCurrentPageURL() {
        return driver.getCurrentUrl();
    }
}
