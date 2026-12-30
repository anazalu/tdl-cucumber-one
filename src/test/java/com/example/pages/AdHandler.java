package com.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Clicks page elements even when a Google ad gets in the way. */
public class AdHandler {
    private static final By IFRAME = By.tagName("iframe");
    private static final By CLOSE_AD_BUTTON = By.id("dismiss-button-element");
    private static final int MAX_FRAME_DEPTH = 2;

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AdHandler(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            System.out.println(">>> Click was blocked, removing ads and retrying: " + locator);
            closeFullScreenAd();
            hideBannerAds();
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }
        // A full-screen ad can also open after a link is clicked; closing it continues to the link.
        if (driver.getCurrentUrl().contains("#google_vignette")) {
            System.out.println(">>> Full-screen ad opened, closed: " + closeFullScreenAd());
        }
    }

    private boolean closeFullScreenAd() {
        try {
            return clickCloseButtonInFrames(0);
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    /** The Close button is inside the ad's iframe, which may be nested in another one. */
    private boolean clickCloseButtonInFrames(int depth) {
        for (WebElement button : driver.findElements(CLOSE_AD_BUTTON)) {
            if (button.isDisplayed()) {
                button.click();
                return true;
            }
        }
        if (depth == MAX_FRAME_DEPTH) {
            return false;
        }
        List<WebElement> frames = driver.findElements(IFRAME);
        for (WebElement frame : frames) {
            try {
                if (!frame.isDisplayed()) {
                    continue;
                }
                driver.switchTo().frame(frame);
            } catch (WebDriverException e) {
                continue; // the ad was reloaded or removed
            }
            if (clickCloseButtonInFrames(depth + 1)) {
                return true;
            }
            driver.switchTo().parentFrame();
        }
        return false;
    }

    /** Banner ads often have no Close button, so hide them. */
    private void hideBannerAds() {
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll('ins.adsbygoogle, iframe[id^=\"aswift_\"]')"
            + ".forEach(ad => ad.style.setProperty('display', 'none', 'important'));");
    }
}
