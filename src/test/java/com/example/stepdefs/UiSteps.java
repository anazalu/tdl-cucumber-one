package com.example.stepdefs;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import com.example.config.WebDriverConfig;
import com.example.fixtures.ScenarioContext;
import com.example.pages.ProductDetailPage;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UiSteps {
    private final WebDriver driver = WebDriverConfig.getDriver();
    private By productsLinkBy = By.xpath("//a[@href='/products']");
    private final By consentButton = By.xpath("//button[@aria-label='Consent']");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    String productLinkByNumber = "//ul/li/a[@href='/product_details/%d']";
    ProductDetailPage productDetailPage = new ProductDetailPage();

    private final ScenarioContext scenarioContext;

    public UiSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Given("I am on the Automation Exercise front page")
    public void i_am_on_the_automation_exercise_page() {
        driver.get("https://www.automationexercise.com/");
        wait.until(ExpectedConditions.elementToBeClickable(consentButton)).click();
    }

    @Then("the page title should be {string}")
    public void checkTitle(String titleText) {
        String actualTitle = driver.getTitle();
        String expectedTitle = titleText;
        Assert.assertEquals(actualTitle, expectedTitle, "Title mismatch");
    }

    @Then("the Products link should contain text {string}")
    public void checkProductsLinkText(String linkText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productsLink = wait.until(ExpectedConditions.visibilityOfElementLocated(productsLinkBy));
        String actualLinkText = productsLink.getText();
        String expectedLinkTextFragment = linkText;
        Assert.assertTrue(actualLinkText.contains(expectedLinkTextFragment), "Link text mismatch");
    }

    @When("I click Products link")
    public void clickProductsLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productsLink = wait.until(ExpectedConditions.elementToBeClickable(productsLinkBy));
        productsLink.click();
    }

    @Then ("the Products page opens that has {string} header")
    public void verifyLocationIsProductsPage(String headerText) {
        // By allProductsHeaderBy = By.xpath("/html/body/section[2]/div[1]/div/div[2]/div/h2");
        // By allProductsHeaderBy = By.xpath("//div[@class='container']/h2");
        By allProductsHeaderBy = By.xpath("//h2[contains(., '" + headerText + "')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement allProductsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeaderBy));
        String actualHeaderText = allProductsHeader.getText().toLowerCase();
        String expectedHeaderText = headerText.toLowerCase();
        Assert.assertEquals(actualHeaderText, expectedHeaderText, "Header text mismatch");
    }

    @When("I add {string} to cart")
    public void i_add_to_cart(String string) {
        By addBlueTopBy = By.xpath("//div[@class='productinfo text-center'][p='Blue Top']/a[@class='btn btn-default add-to-cart']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addBlueTop = wait.until(ExpectedConditions.elementToBeClickable(addBlueTopBy));
        addBlueTop.click();
    }

    @When("I click on the cart link")
    public void i_click_on_the_cart_link() {
        By viewCartBy = By.xpath("//div[@class='modal-content']//div[@class='modal-body']//a[@href='/view_cart']/u");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(viewCartBy));
        viewCart.click();
    }

    @Then("I should have {string} in my cart")
    public void have_in_my_cart(String productNameText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productInCart = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//table[@id='cart_info_table']//tr[contains(td[@class='cart_description']//h4/a, '" + productNameText + "')]")
            ));
        Assert.assertNotNull(productInCart, "Product '" + productNameText + "' not found in the cart");
    }

    @When("I add these items to cart")
    public void i_add_multiple_products(DataTable dataTable) {
        List<String> items = dataTable.asList(String.class);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for (String item : items) {
            By addItemBy = By.xpath("//div[@class='productinfo text-center'][p='" + item + "']/a[@class='btn btn-default add-to-cart']");
            WebElement addItem = wait.until(ExpectedConditions.elementToBeClickable(addItemBy));
            addItem.click();

            By continueShoppingBy = By.xpath("//div[@class='modal-content']//div[@class='modal-footer']//button");
            WebElement continueShopping = wait.until(ExpectedConditions.elementToBeClickable(continueShoppingBy));
            continueShopping.click();
        }
    }

    @Then("I should have the items in cart")
    public void i_have_added_multiple_products(DataTable dataTable) {
        By goToCartBy = By.xpath("//ul[@class='nav navbar-nav']//a[@href='/view_cart']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement goToCart = wait.until(ExpectedConditions.elementToBeClickable(goToCartBy));
        goToCart.click();

        List<String> items = dataTable.asList(String.class);
        for (String item : items) {
            WebElement productInCart = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table[@id='cart_info_table']//tr[contains(td[@class='cart_description']//h4/a, '" + item + "')]")
                ));
            Assert.assertNotNull(productInCart, "Product '" + item + "' not found in the cart");
        }
    }

    @After()
    public void closeBrowser() {
        WebDriverConfig.quitDriver();
    }

    @When("user goes to product {int}")
    public void userGoesToProduct(Integer number) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By productXpath = By.xpath(String.format(productLinkByNumber, number));
        wait.until(ExpectedConditions.elementToBeClickable(productXpath)).click();
    }

    @And("user submits comments")
    public void userSubmitsComments() {
        productDetailPage.pageIsDisplayed();
        productDetailPage.insertReview(scenarioContext.get("commentInput", Map.class));
        productDetailPage.clickSubmit();
    }

    @Then("message is displayed")
    public void messageDisplayed() {
        productDetailPage.verifyMessageDisplayed();
    }
}
