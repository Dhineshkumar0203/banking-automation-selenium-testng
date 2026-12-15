package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

	private final WebDriver driver;

	// Locators are kept in ONE place
	private final By registerLink = By.linkText("Register");
	private final By firstName = By.id("customer.firstName");
	private final By lastName = By.id("customer.lastName");
	private final By street = By.id("customer.address.street");
	private final By city = By.id("customer.address.city");
	private final By state = By.id("customer.address.state");
	private final By zipCode = By.id("customer.address.zipCode");
	private final By phone = By.id("customer.phoneNumber");
	private final By ssn = By.id("customer.ssn");
	private final By usernameBox = By.id("customer.username");
	private final By passwordBox = By.id("customer.password");
	private final By confirmBox = By.id("repeatedPassword");
	private final By registerButton = By.cssSelector("input[value='Register']");
	private final By welcomeHeading = By.xpath("//h1[contains(text(),'Welcome')]");

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
	}

	private void type(By locator, String text) {
		WebElement box = driver.findElement(locator);
		box.clear();
		box.sendKeys(text);
	}

	public void registerCustomer(String username, String password) {
		driver.findElement(registerLink).click();

		type(firstName, "Test");
		type(lastName, "Customer");
		type(street, "12 Main Street");
		type(city, "Chennai");
		type(state, "Tamil Nadu");
		type(zipCode, "600001");
		type(phone, "9876543210");
		type(ssn, "123-45-6789"); // fake data only
		type(usernameBox, username);
		type(passwordBox, password);
		type(confirmBox, password);

		driver.findElement(registerButton).click();
	}

	public String getWelcomeText() {
		WebElement heading = new WebDriverWait(driver, Duration.ofSeconds(15))
				.until(ExpectedConditions.visibilityOfElementLocated(welcomeHeading));
		return heading.getText();
	}
}