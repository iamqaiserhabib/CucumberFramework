package StepDefinition;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObject.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;



public class StepDef {
	
	public WebDriver driver;
	public LoginPage loginPg;

	@Given("User Launch Chrome browser")
	public void user_launch_chrome_browser() {
	    WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    loginPg = new LoginPage(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
	    driver.get(url);
	}

	@When("User enters Email as {string} and Password as {string}")
	public void user_enters_email_as_and_password_as(String emailAdd, String passwd) {
	    loginPg.enterEmail(emailAdd);
	    loginPg.enterPassword(passwd);
	}

	@When("Click on Login")
	public void click_on_login() {
	    loginPg.clickOnLoginButton();
	}
	
	public void handleAlertIfPresent() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        System.out.println("Alert found with text: " + alert.getText());
	        alert.accept(); // or alert.dismiss()
	    } catch (TimeoutException e) {
	        System.out.println("No alert present.");
	    }
	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String expectedPageTitle) {
		handleAlertIfPresent(); // ✅ Call this before getTitle
	    String actualTitle = driver.getTitle();
	    org.junit.Assert.assertEquals("Page title mismatch!", expectedPageTitle, actualTitle);
	}

	@When("User click on Log out link")
	public void user_click_on_log_out_link() {
	    loginPg.clickOnLogoutButton();
	}

	@Then("close browser")
	public void close_browser() {
	    driver.quit();
	}
}
