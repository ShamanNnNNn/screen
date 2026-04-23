package org.example.testing;

import org.example.config.DriverConfig;
import org.example.pages.MainPage;
import org.example.utils.ScreenshotUtil;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Скриншотное тестирование")
@Feature("TechShop - Работа с корзиной")
public class ProductButtonTests {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        DriverConfig.initDriver("chrome");
        driver = DriverConfig.getDriver();
        mainPage = new MainPage(driver);
    }

    @AfterEach
    public void tearDown() {
        DriverConfig.quitDriver();
    }

    @Test
    @Story("Добавление товара в корзину")
    @Description("Тест нажатия на кнопку 'В корзину' с визуальной фиксацией")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddToCartWithScreenshots() throws InterruptedException {
        mainPage.open();
        ScreenshotUtil.takeFullScreenshot(driver, "01_site_opened");

        WebElement productCard = mainPage.getSecondProductCard();
        ScreenshotUtil.takeElementScreenshot(driver, productCard, "02_product_card_before");

        String title = mainPage.getSecondProductTitle();
        String price = mainPage.getSecondProductPrice();
        String buttonTextBefore = mainPage.getButtonText();

        System.out.println("Название: " + title);
        System.out.println("Цена: " + price);
        System.out.println("Кнопка: " + buttonTextBefore);

        mainPage.clickSecondProductButton();
        Thread.sleep(1000);

        ScreenshotUtil.takeElementScreenshot(driver, productCard, "03_product_card_after");
        ScreenshotUtil.takeFullScreenshot(driver, "04_page_after_click");

        String buttonTextAfter = mainPage.getButtonText();
        System.out.println("Кнопка после: " + buttonTextAfter);

        try {
            Thread.sleep(500);
            WebElement notification = driver.findElement(By.cssSelector("[class*='toast'], [class*='notification'], [role='alert']"));
            if (notification.isDisplayed()) {
                ScreenshotUtil.takeElementScreenshot(driver, notification, "05_notification");
                System.out.println("Уведомление: " + notification.getText());
            }
        } catch (Exception e) {
            System.out.println("Уведомлений не найдено");
        }

        assertThat(title).isNotEmpty();
        assertThat(price).isNotEmpty();
        assertThat(buttonTextBefore).isEqualTo("В корзину");

        System.out.println("\n ТЕСТ ПРОЙДЕН");
    }

    @Test
    @Story("Визуальное тестирование")
    @Description("Сравнение скриншотов карточки товара до и после добавления")
    @Severity(SeverityLevel.NORMAL)
    public void testVisualRegression() throws InterruptedException {
        mainPage.open();

        WebElement productCard = mainPage.getSecondProductCard();
        ScreenshotUtil.takeElementScreenshot(driver, productCard, "visual_before");

        mainPage.clickSecondProductButton();
        Thread.sleep(1000);

        ScreenshotUtil.takeElementScreenshot(driver, productCard, "visual_after");

        System.out.println("Скриншоты для визуального сравнения созданы");
    }
}