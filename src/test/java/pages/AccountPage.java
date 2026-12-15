package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountPage {

	private final WebDriver driver;

	// ---------- Locators (all in ONE place) ----------

	// Accounts Overview
	private final By overviewHeading = By.xpath("//h1[contains(text(),'Accounts Overview')]");
	private final By accountRows = By.cssSelector("#accountTable tbody tr");

	// Open New Account
	private final By accountTypeDropdown = By.id("type");
	private final By openAccountButton = By.cssSelector("input[value='Open New Account']");
	private final By newAccountIdLabel = By.id("newAccountId");

	// Transfer Funds
	private final By amountBox = By.id("amount");
	private final By fromAccountDropdown = By.id("fromAccountId");
	private final By toAccountDropdown = By.id("toAccountId");
	private final By transferButton = By.cssSelector("input[value='Transfer']");
	private final By transferComplete = By.xpath("//h1[contains(text(),'Transfer Complete')]");

	// Bill Pay
	private final By payeeName = By.name("payee.name");
	private final By payeeStreet = By.name("payee.address.street");
	private final By payeeCity = By.name("payee.address.city");
	private final By payeeState = By.name("payee.address.state");
	private final By payeeZip = By.name("payee.address.zipCode");
	private final By payeePhone = By.name("payee.phoneNumber");
	private final By payeeAccount = By.name("payee.accountNumber");
	private final By verifyAccount = By.name("verifyAccount");
	private final By billAmount = By.name("amount");
	private final By billFromAccount = By.name("fromAccountId");
	private final By sendPaymentButton = By.cssSelector("input[value='Send Payment']");
	private final By billComplete = By.xpath("//h1[contains(text(),'Bill Payment Complete')]");

	// Request Loan
	private final By loanAmountBox = By.id("amount");
	private final By downPaymentBox = By.id("downPayment");
	private final By loanFromAccount = By.id("fromAccountId");
	private final By applyNowButton = By.cssSelector("input[value='Apply Now']");
	private final By loanProcessed = By.xpath("//h1[contains(text(),'Loan Request Processed')]");

	// Logout
	private final By loginUsernameBox = By.name("username");

	public AccountPage(WebDriver driver) {
		this.driver = driver;
	}

	// ---------- helpers ----------

	private WebDriverWait waitFor() {
		return new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// dropdowns are filled by AJAX -> wait until options are loaded
	private void waitForOptions(By optionsLocator, int minCount) {
		waitFor().until(d -> d.findElements(optionsLocator).size() >= minCount);
	}

	private void clickMenu(String linkText) {
		driver.findElement(By.linkText(linkText)).click();
	}

	private void type(By locator, String text) {
		WebElement box = driver.findElement(locator);
		box.clear();
		box.sendKeys(text);
	}

	private boolean isShown(By locator) {
		return waitFor().until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	}

	// ---------- actions ----------

	public String openAccountsOverview() {
		clickMenu("Accounts Overview");
		return waitFor().until(ExpectedConditions.visibilityOfElementLocated(overviewHeading)).getText();
	}

	public int getAccountRowCount() {
		waitForOptions(accountRows, 1);
		return driver.findElements(accountRows).size();
	}

	// returns the new account number
	public String openSavingsAccount() {
		clickMenu("Open New Account");
		waitForOptions(By.cssSelector("#fromAccountId option"), 1);

		new Select(driver.findElement(accountTypeDropdown)).selectByVisibleText("SAVINGS");
		driver.findElement(openAccountButton).click();

		return waitFor().until(ExpectedConditions.visibilityOfElementLocated(newAccountIdLabel)).getText();
	}

	public boolean transferFunds(String amount, String toAccountId) {
		clickMenu("Transfer Funds");
		waitForOptions(By.cssSelector("#toAccountId option"), 2);

		type(amountBox, amount);
		new Select(driver.findElement(fromAccountDropdown)).selectByIndex(0);
		new Select(driver.findElement(toAccountDropdown)).selectByValue(toAccountId);
		driver.findElement(transferButton).click();

		return isShown(transferComplete);
	}

	public boolean payBill(String amount) {
		clickMenu("Bill Pay");

		type(payeeName, "Electricity Board");
		type(payeeStreet, "5 Power Road");
		type(payeeCity, "Chennai");
		type(payeeState, "Tamil Nadu");
		type(payeeZip, "600002");
		type(payeePhone, "9123456780");
		type(payeeAccount, "12345");
		type(verifyAccount, "12345");
		type(billAmount, amount);

		waitForOptions(By.cssSelector("select[name='fromAccountId'] option"), 1);
		new Select(driver.findElement(billFromAccount)).selectByIndex(0);
		driver.findElement(sendPaymentButton).click();

		return isShown(billComplete);
	}

	public boolean requestLoan(String loanAmount, String downPayment) {
		clickMenu("Request Loan");

		type(loanAmountBox, loanAmount);
		type(downPaymentBox, downPayment);

		waitForOptions(By.cssSelector("#fromAccountId option"), 1);
		new Select(driver.findElement(loanFromAccount)).selectByIndex(0);
		driver.findElement(applyNowButton).click();

		return isShown(loanProcessed);
	}

	public boolean logout() {
		clickMenu("Log Out");
		return isShown(loginUsernameBox);
	}
}