package tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	private LoginPage loginPage;

	// New browser for every test method
	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		startBrowser();
		loginPage = new LoginPage(driver);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		stopBrowser();
	}

	// invocationCount -> this test runs 2 times
	@Test(priority = 1, groups = { "smoke" }, invocationCount = 2)
	public void verifyHomePageTitle() {
		String title = driver.getTitle();
		System.out.println("Title: " + title);
		assertTrue(title.contains("ParaBank"), "Title does not contain ParaBank");
	}

	@Test(priority = 2, groups = { "smoke" })
	public void verifyLoginFormElements() {
		assertTrue(loginPage.isUsernameDisplayed(), "Username box not visible");
		assertTrue(loginPage.isPasswordDisplayed(), "Password box not visible");
		assertTrue(loginPage.isLoginButtonEnabled(), "Login button not enabled");
	}

	// DataProvider -> same test, many data sets
	@DataProvider(name = "invalidLogins")
	public Object[][] invalidLogins() {
		return new Object[][] {
			{ "", "", "Please enter a username and password." },
			{ "wronguser", "wrong123", "" }
		};
	}

	@Test(priority = 3, groups = { "regression" }, dataProvider = "invalidLogins")
	public void verifyInvalidLogin(String user, String pass, String expectedError) {
		loginPage.login(user, pass);

		String actualError = loginPage.getErrorMessage();
		System.out.println("Error shown: " + actualError);

		if (expectedError.isEmpty()) {
			// site message changes sometimes -> just check that SOME error is shown
			assertFalse(actualError.isEmpty(), "No error message shown");
		} else {
			assertEquals(actualError, expectedError);
		}
	}

	// enabled = false -> this test is skipped
	@Test(priority = 4, enabled = false)
	public void forgotLoginInfoTest() {
		driver.findElement(By.linkText("Forgot login info?")).click();
	}
}