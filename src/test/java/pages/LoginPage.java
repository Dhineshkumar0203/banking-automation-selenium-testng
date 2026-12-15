package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private final WebDriver driver;

	// Locators are kept in ONE place
	private final By usernameBox = By.name("username");
	private final By passwordBox = By.name("password");
	private final By loginButton = By.cssSelector("input[value='Log In']");
	private final By errorMessage = By.cssSelector("p.error");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isUsernameDisplayed() {
		return driver.findElement(usernameBox).isDisplayed();
	}

	public boolean isPasswordDisplayed() {
		return driver.findElement(passwordBox).isDisplayed();
	}

	public boolean isLoginButtonEnabled() {
		return driver.findElement(loginButton).isEnabled();
	}

	public void login(String user, String pass) {
		driver.findElement(usernameBox).sendKeys(user);
		driver.findElement(passwordBox).sendKeys(pass);
		driver.findElement(loginButton).click();
	}

	// Waits until the error message has some text, then returns it
	public String getErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.ignoring(StaleElementReferenceException.class)
			.until(d -> !d.findElement(errorMessage).getText().trim().isEmpty());
		return driver.findElement(errorMessage).getText();
	}
}