package com.example.pages;

import com.example.config.WebDriverConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class ProductDetailPage {
    private final WebDriver driver = WebDriverConfig.getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    private By SUBMIT_BUTTON = By.id("button-review");
    private By NAME_INPUT = By.id("name");
    private By EMAIL_INPUT = By.id("email");
    private By TEXT_INPUT = By.id("review");
    private By REVIEW_HEADING = By.xpath("//ul/li/a[@href='#reviews']");
    private By CONFIRM_MESSAGE = By.xpath("//div/span[contains (text(), 'Thank you')]");

    public void pageIsDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(REVIEW_HEADING));
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON)).click();
    }

    public void sendReview(Map<String, String> commentInput) {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(NAME_INPUT)).sendKeys("name");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT)).sendKeys("name@one.lv");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(TEXT_INPUT)).sendKeys("Review text");
        wait.until(ExpectedConditions.visibilityOfElementLocated(NAME_INPUT)).sendKeys(commentInput.get("name"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT)).sendKeys(commentInput.get("email").replace("[", "").replace("]", ""));
        wait.until(ExpectedConditions.visibilityOfElementLocated(TEXT_INPUT)).sendKeys(commentInput.get("body"));

        clickSubmit();
    }

    public void verifyMessageDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CONFIRM_MESSAGE));
        System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(CONFIRM_MESSAGE)).getText());
    }
}
