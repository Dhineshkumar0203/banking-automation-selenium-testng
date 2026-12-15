package tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AccountPage;
import pages.RegisterPage;

/*
 * End-to-end banking flow in ONE browser session:
 * Register -> Accounts Overview -> Open Savings Account -> Transfer Funds -> Bill Pay -> Request Loan -> Logout
 */
public class BankingFlowTest extends BaseTest {

	private RegisterPage registerPage;
	private AccountPage accountPage;

	private String username;
	private final String password = "Pass@123";
	private String newAccountId; // saved in openSavingsAccount(), used in transferFunds()

	// One browser for the whole class
	@BeforeClass(alwaysRun = true)
	public void setUp() {
		startBrowser();
		registerPage = new RegisterPage(driver);
		accountPage = new AccountPage(driver);
		username = "user" + System.currentTimeMillis(); // unique username every run
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		stopBrowser();
	}

	@Test(priority = 1, groups = { "smoke", "regression" })
	public void registerNewCustomer() {
		registerPage.registerCustomer(username, password);

		String welcome = registerPage.getWelcomeText();
		assertTrue(welcome.contains(username), "Welcome message not shown");
	}

	// dependsOnMethods -> runs only if registerNewCustomer passed
	@Test(priority = 2, groups = { "regression" }, dependsOnMethods = "registerNewCustomer")
	public void verifyAccountsOverview() {
		assertEquals(accountPage.openAccountsOverview(), "Accounts Overview");
		assertTrue(accountPage.getAccountRowCount() > 0, "No accounts found");
	}

	@Test(priority = 3, groups = { "regression" }, dependsOnMethods = "registerNewCustomer")
	public void openSavingsAccount() {
		newAccountId = accountPage.openSavingsAccount();
		System.out.println("New savings account id: " + newAccountId);
		assertFalse(newAccountId.isEmpty(), "New account number is empty");
	}

	@Test(priority = 4, groups = { "regression" }, dependsOnMethods = "openSavingsAccount")
	public void transferFunds() {
		assertTrue(accountPage.transferFunds("100", newAccountId), "Transfer not completed");
	}

	@Test(priority = 5, groups = { "regression" }, dependsOnMethods = "openSavingsAccount")
	public void payBill() {
		assertTrue(accountPage.payBill("50"), "Bill payment not completed");
	}

	@Test(priority = 6, groups = { "regression" }, dependsOnMethods = "registerNewCustomer")
	public void requestLoan() {
		assertTrue(accountPage.requestLoan("1000", "100"), "Loan request not processed");
	}

	// alwaysRun = true -> logout runs even if transfer / bill pay / loan failed
	@Test(priority = 7, groups = { "smoke", "regression" }, dependsOnMethods = "registerNewCustomer", alwaysRun = true)
	public void logout() {
		assertTrue(accountPage.logout(), "Login page not shown after logout");
	}
}