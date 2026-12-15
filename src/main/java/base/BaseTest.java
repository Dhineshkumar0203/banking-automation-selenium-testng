package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

	// public, because TestListener needs the driver to take a screenshot on failure
	public WebDriver driver;

	protected static final String BASE_URL = "https://parabank.parasoft.com/parabank/index.htm";

	// Browser commands: launch, maximize, get()
	public void startBrowser() {
		// Selenium 4.6+ downloads the correct chromedriver automatically,
		// so System.setProperty("webdriver.chrome.driver", ...) is not needed.
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(BASE_URL);
	}

	// quit() closes all windows and ends the session
	public void stopBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

	// Explicit wait (replaces Thread.sleep)
	protected WebDriverWait waitFor() {
		return new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// Some dropdowns on the site are filled by AJAX, so wait until options are loaded
	protected void waitForOptions(By dropdownOptions, int minCount) {
		waitFor().until(d -> d.findElements(dropdownOptions).size() >= minCount);
	}
}