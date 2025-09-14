package PageObject;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddNewCustomerPage {
	
	public WebDriver ldriver;
	
	public AddNewCustomerPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(ldriver, this);
	}
	
	@FindBy(xpath = "//li[a[@class='nav-link' and .//p[normalize-space()='Customers']]]")
    WebElement customersMenu;
	
	@FindBy(xpath = "//ul[@class='nav nav-treeview']//a[@href='/Admin/Customer/List']")
    WebElement customersSubMenu;
	
	@FindBy(xpath = "(//a[normalize-space()='Add new'])[1]")
	WebElement btnAddNew;
	
	@FindBy(xpath = "(//input[@id='Email'])[1]")
	WebElement enterEmail;
	
	@FindBy(xpath = "(//input[@id='Password'])[1]")
	WebElement enterPassword;
	
	@FindBy(xpath = "(//input[@id='FirstName'])[1]")
	WebElement enterFirstName;
	
	@FindBy(xpath = "(//input[@id='LastName'])[1]")
	WebElement enterLastName;
	
	@FindBy(xpath = "(//input[@id='Gender_Male'])[1]")
	WebElement selectGender;
	
	@FindBy(xpath = "(//input[@id='Company'])[1]")
	WebElement enterCompanyName;
	
	@FindBy(xpath = "(//input[@id='IsTaxExempt'])[1]")
	WebElement selectTaxExempt;
	
	@FindBy(xpath = "//div[@class='input-group-append']//span[@role='combobox']")
	WebElement clickNewsletterField;
	
	@FindBy(xpath = "//span[@class='select2-dropdown select2-blue select2-dropdown--above']")
	WebElement clickNewsletterItem;
	
	@FindBy(xpath = "//div[@class='input-group-append input-group-required']//ul[@class='select2-selection__rendered']")
	WebElement clickCustmerRolesDropdown;
	
	@FindBy(xpath = "//li[@id='select2-SelectedCustomerRoleIds-result-eo52-1']")
	WebElement listItemAdministrator;
	
	@FindBy(xpath = "(//select[@id='VendorId'])[1]")
	WebElement clickOnVendorDropdown;
	
	@FindBy(xpath = "(//input[@id='MustChangePassword'])[1]")
	WebElement clickCustomerMustChangePassword;
	
	@FindBy(xpath = "(//textarea[@id='AdminComment'])[1]")
	WebElement enterAdminComment;
	
	@FindBy(xpath = "(//button[@name='save'])[1]")
	WebElement saveButton;
	
	public String getTitle() {
		return ldriver.getTitle();
	}
	
	public void clickOnCutomerMenu() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(customersMenu));

        try {
            Actions actions = new Actions(ldriver);
            actions.moveToElement(customersMenu).click().perform();
        } catch (Exception e) {
            // If normal click fails, use JS click
            ((JavascriptExecutor) ldriver).executeScript("arguments[0].click();", customersMenu);
        }

        // Wait until submenu is visible
        wait.until(ExpectedConditions.visibilityOf(customersSubMenu));
	}
	
	public void clickOnCustomerMenuItem() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

	    // Ensure submenu is now visible and clickable
	    wait.until(ExpectedConditions.elementToBeClickable(customersSubMenu));

	    ((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", customersSubMenu);
	    customersSubMenu.click();
	}
	
	public void clickOnAddNewBtn() {
		btnAddNew.click();
	}
	
	public void enterEmail(String email) {
		enterEmail.sendKeys(email);
	}
	
	public void enterPassword(String password) {
		enterPassword.sendKeys(password);
	}
	
	public void enterFirstName(String firstName) {
		enterFirstName.sendKeys(firstName);
	}
	
	public void enterLastName(String lastName) {
		enterLastName.sendKeys(lastName);
	}
	
	public void selectGender() {
		selectGender.click();
	}
	
	public void enterCompanyName(String companyName) {
		enterCompanyName.sendKeys(companyName);
	}
	
	public void clickTaxExempt() {
		selectTaxExempt.click();
	}
	
	public void clickNewsletterField() {
		clickNewsletterField.click();
	}
	
	public void clickNewsletterItem() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(clickNewsletterItem));
		clickNewsletterItem.click();
	}
	
	public void clickCustomerRolesDropdown() {
		clickCustmerRolesDropdown.click();
	}
	
	public void clickOnListItemAdministrator() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(listItemAdministrator));
		listItemAdministrator.click();
	}
	
	public void clickAndSelectVendor() {
		clickOnVendorDropdown.click();
		Select select = new Select(clickOnVendorDropdown);
		select.selectByVisibleText("Vendor 1");
	}
	
	public void clickOnCustomerMustChangePasswordCheckbox() {
		clickCustomerMustChangePassword.click();
	}
	
	public void enterAdminComment(String adminComment) {
		enterAdminComment.sendKeys(adminComment);
	}
	
	public void clickOnSaveButton() {
		saveButton.click();
	}

}
