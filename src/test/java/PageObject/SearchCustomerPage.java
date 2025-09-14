package PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchCustomerPage {

	public WebDriver ldriver;
	
	public SearchCustomerPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(id="SearchEmail")
	WebElement searchEmail;
	
	@FindBy(id="search-customers")
	WebElement searchBtn;
	
	@FindBy(xpath = "//div[@class='dt-scroll-body']")
	WebElement searchResult;
	
	@FindBy(xpath = "//div[@class='dt-scroll-body']/table/tbody/tr")
	List<WebElement> tableRows;
	
//	@FindBy(xpath = "//div[@class='dt-scroll-body']/table/tbody/tr[1]/td")
//	List<WebElement> tableColumns;
	
	@FindBy(id="SearchFirstName")
	WebElement searchFirstName;
	
	@FindBy(id="SearchLastName")
	WebElement searchLastName;
	
	public void enterEmail(String email) {
		searchEmail.sendKeys(email);
	}
	
	public void clickSearchButton() {
		searchBtn.click();
	}
	
	public boolean searchCustomerByEmail(String email) {
		boolean found = false;
		int totalRows = tableRows.size();
//		int totalColumns = tableColumns.size();
		
		for(int i=1; i<=totalRows; i++) {
			WebElement ele = ldriver.findElement(By.xpath("//div[@class='dt-scroll-body']/table/tbody/tr["+i+"]/td[2]"));
			String actualEmail = ele.getText();
			
			if(actualEmail.equals(email)) {
				found = true;
			}
		}
		return found;
	}

	public void searchFirstName(String firstName) {
		searchFirstName.sendKeys(firstName);
	}
	
	public void searchLastName(String lastName) {
		searchLastName.sendKeys(lastName);
	}
	
	public boolean searchCustomerByName(String name) {
		boolean found = false;
		int totalRows = tableRows.size();
		
		for(int i=1; i<=totalRows; i++) {
			WebElement ele = ldriver.findElement(By.xpath("//div[@class='dt-scroll-body']/table/tbody/tr["+i+"]/td[3]"));
			String actualName = ele.getText();
			
			if(actualName.equals(name)) {
				found = true;
				break;
			}
		}
		return found;
	}
}
