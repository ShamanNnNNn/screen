package org.example.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {
    private static final String SCREENSHOT_DIR = "target/screenshots/";

    static {
        try {
            Files.createDirectories(Paths.get(SCREENSHOT_DIR));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static byte[] takeFullScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            saveScreenshotLocally(screenshot, screenshotName);

            attachToAllure(screenshot, screenshotName);

            return screenshot;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static byte[] takeElementScreenshot(WebDriver driver, WebElement element, String screenshotName) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            Thread.sleep(500);

            File screenshot = element.getScreenshotAs(OutputType.FILE);
            byte[] screenshotBytes = Files.readAllBytes(screenshot.toPath());

            saveScreenshotLocally(screenshotBytes, screenshotName);

            attachToAllure(screenshotBytes, screenshotName);

            return screenshotBytes;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] takeAreaScreenshot(WebDriver driver, Point point, Dimension size, String screenshotName) {
        try {
            byte[] fullScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            BufferedImage fullImage = ImageIO.read(new ByteArrayInputStream(fullScreenshot));

            BufferedImage areaImage = fullImage.getSubimage(point.getX(), point.getY(),
                    size.getWidth(), size.getHeight());

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(areaImage, "png", baos);
            byte[] areaScreenshot = baos.toByteArray();

            saveScreenshotLocally(areaScreenshot, screenshotName);
            attachToAllure(areaScreenshot, screenshotName);

            return areaScreenshot;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] takeScreenshotAfterAction(WebDriver driver, Runnable action, String screenshotName) {
        action.run();
        return takeFullScreenshot(driver, screenshotName);
    }

    private static void saveScreenshotLocally(byte[] screenshot, String name) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = SCREENSHOT_DIR + name + "_" + timestamp + ".png";
            Files.write(Paths.get(filename), screenshot);
            System.out.println("Screenshot saved: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void attachToAllure(byte[] screenshot, String name) {
        Allure.addAttachment(name + " - " + LocalDateTime.now(), "image/png",
                new ByteArrayInputStream(screenshot), ".png");
    }
}