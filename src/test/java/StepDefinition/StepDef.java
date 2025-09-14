package StepDefinition;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObject.AddNewCustomerPage;
import PageObject.LoginPage;
import PageObject.SearchCustomerPage;
import Utitlities.ReadConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;



public class StepDef extends BaseClass {
	
	@Before
	public void setup() throws IOException {
		readConfig = new ReadConfig();
		String browser = readConfig.getBrowser();
		
		switch(browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
		    driver = new ChromeDriver();
		    break;
		case "msedge":
			WebDriverManager.edgedriver().setup();
		    driver = new EdgeDriver();
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
		    driver = new FirefoxDriver();
		    break;
		default:
			driver = null;
			break;
		}
		
		log = LogManager.getLogger("StepDef");
		
	    
	    log.info("Setup one executed");
	}

	@Given("User Launch Chrome browser")
	public void user_launch_chrome_browser() {
	    
	    loginPg = new LoginPage(driver);
	    addNewCustPg = new AddNewCustomerPage(driver);
	    searchCustPg = new SearchCustomerPage(driver);
	    log.info("User launched chrome browser");
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
	    driver.get(url);
	    log.info("URL opened");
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
		handleAlertIfPresent();
	    String actualTitle = driver.getTitle();
	    org.junit.Assert.assertEquals("Page title mismatch!", expectedPageTitle, actualTitle);
	}

	@When("User click on Log out link")
	public void user_click_on_log_out_link() {
	    loginPg.clickOnLogoutButton();
	}

	@Then("close browser")
	public void close_browser() {
		driver.close();
//	    driver.quit();
	}
	
	
	////////////////////////Add New Customer///////////////////////////////
	@Then("User can view Dashboad")
	public void user_can_view_dashboad() throws InterruptedException {
		Thread.sleep(3000);
		String actualTitle = addNewCustPg.getTitle();
		String expectedTitle = "Dashboard / nopCommerce administration";
		if(actualTitle.equals(expectedTitle)) {
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
		Thread.sleep(3000);
	}

	@When("User click on customers Menu")
	public void user_click_on_customers_menu() throws InterruptedException {
		addNewCustPg.clickOnCutomerMenu();
		Thread.sleep(3000);
	}

	@When("click on customers Menu Item")
	public void click_on_customers_menu_item() throws InterruptedException {
		addNewCustPg.clickOnCustomerMenuItem();
		Thread.sleep(3000);
	}

	@When("click on Add new button")
	public void click_on_add_new_button() {
		addNewCustPg.clickOnAddNewBtn();
	}

	@Then("User can view Add new customer page")
	public void user_can_view_add_new_customer_page() {
	    String actualTitle = addNewCustPg.getTitle();
	    String expectedTitle = "Add a new customer / nopCommerce administration";
	    if(actualTitle.equals(expectedTitle)) {
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
	}

	@When("User enter customer info")
	public void user_enter_customer_info() {
//		addNewCustPg.enterEmail("newcustmer8@yopmail.com");
		addNewCustPg.enterEmail(generateEmailId()+"@gmail.com");
		addNewCustPg.enterPassword("123456789");
		addNewCustPg.enterFirstName("Test");
		addNewCustPg.enterLastName("Customer");
		addNewCustPg.selectGender();
		addNewCustPg.enterCompanyName("New Company");
		addNewCustPg.clickTaxExempt();
		addNewCustPg.clickNewsletterField();
		addNewCustPg.clickNewsletterItem();
//		addNewCustPg.clickCustomerRolesDropdown();
//		addNewCustPg.clickOnListItemAdministrator();
		addNewCustPg.clickAndSelectVendor();
		addNewCustPg.clickOnCustomerMustChangePasswordCheckbox();
		addNewCustPg.enterAdminComment("First Comment");
	}

	@When("click on Save button")
	public void click_on_save_button() throws InterruptedException {
		Thread.sleep(2000);
		addNewCustPg.clickOnSaveButton();
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String expectedConfirmationMsg) {
	    String bodyTagText = driver.findElement(By.tagName("Body")).getText();
	    if(bodyTagText.contains(expectedConfirmationMsg)) {
	    	Assert.assertTrue(true);
	    }
	    else {
	    	Assert.assertTrue(false);
	    }
	}
	
	/////////////////////Search Customer////////////////////////////////////////
	@When("Enter customer EMail")
	public void enter_customer_e_mail() {
		searchCustPg.enterEmail("IZLpiX@gmail.com");
	}

	@When("Click on search button")
	public void click_on_search_button() throws InterruptedException {
		searchCustPg.clickSearchButton();
		Thread.sleep(3000);
	}

	@Then("User should found Email in the Search table")
	public void user_should_found_email_in_the_search_table() {
	    String expectedEmail = "IZLpiX@gmail.com";
	    
	    Assert.assertTrue(searchCustPg.searchCustomerByEmail(expectedEmail));
//	    if(searchCustPg.searchCustomerByEmail(expectedEmail)==true) {
//	    	Assert.assertTrue(true);
//	    }
//	    else {
//	    	Assert.assertTrue(false);
//	    }
	}
	
	///////////////////////SEARCH BY CUSTOMER NAME//////////////////
	
	@When("Enter customer FirstName")
	public void enter_customer_first_name() {
		searchCustPg.searchFirstName("Victoria");
	}

	@When("Enter customer LastName")
	public void enter_customer_last_name() {
		searchCustPg.searchLastName("Terces");
	}

	@Then("User should found Name in the Search table")
	public void user_should_found_name_in_the_search_table() {
		String expectedName = "Victoria Terces";
	    
	    Assert.assertTrue(searchCustPg.searchCustomerByName(expectedName));
	}
	
	@After
	public void tearDown(Scenario sc) throws IOException {
		if(sc.isFailed()==true) {
			String fileWithPath = "C:\\Users\\admin\\eclipse-workspace\\CucumberFramework\\Screenshot\\failedScreenshot.png";
			TakesScreenshot scrShot = ((TakesScreenshot)driver);
			File scrFile = scrShot.getScreenshotAs(OutputType.FILE);
			
			File destFile = new File(fileWithPath);
			FileUtils.copyFile(scrFile, destFile);
		}
		driver.quit();
	}
}
