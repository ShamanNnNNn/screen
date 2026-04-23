package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class MainPage extends BasePage {

    private final String secondProductButtonSelector = "#root > div > main > div > section:nth-child(3) > div > div.grid.grid-cols-1.sm\\:grid-cols-2.lg\\:grid-cols-4.gap-6 > div:nth-child(2) > div > button";

    private final String secondProductTitleSelector = "#root > div > main > div > section:nth-child(3) > div > div.grid.grid-cols-1.sm\\:grid-cols-2.lg\\:grid-cols-4.gap-6 > div:nth-child(2) > div > h3";

    private final String secondProductPriceSelector = "#root > div > main > div > section:nth-child(3) > div > div.grid.grid-cols-1.sm\\:grid-cols-2.lg\\:grid-cols-4.gap-6 > div:nth-child(2) > div > div.flex.items-center.justify-between > span";

    private final String altTitleSelector = ".grid > div:nth-child(2) h3";
    private final String altPriceSelector = ".grid > div:nth-child(2) span:first-child";

    private final String secondProductCardSelector = ".grid > div:nth-child(2)";

    public MainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://buggy-training-website.vercel.app/");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".grid")));
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public void clickSecondProductButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(secondProductButtonSelector)
        ));
        button.click();
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }

    public String getSecondProductTitle() {
        try {
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(secondProductTitleSelector)
            ));
            return title.getText();
        } catch (Exception e) {
            try {
                WebElement title = driver.findElement(By.cssSelector(altTitleSelector));
                return title.getText();
            } catch (Exception ex) {
                return "Title not found";
            }
        }
    }

    public String getSecondProductPrice() {
        try {
            WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(secondProductPriceSelector)
            ));
            return price.getText();
        } catch (Exception e) {
            try {
                WebElement price = driver.findElement(By.cssSelector(altPriceSelector));
                return price.getText();
            } catch (Exception ex) {
                return "Price not found";
            }
        }
    }

    public String getButtonText() {
        WebElement button = driver.findElement(By.cssSelector(secondProductButtonSelector));
        return button.getText();
    }
    public WebElement getSecondProductCard() {
        return driver.findElement(By.cssSelector(secondProductCardSelector));
    }
}