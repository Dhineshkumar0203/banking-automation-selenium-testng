package listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

// Listener = monitors test start / success / failure / skip
public class TestListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("START   : " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("PASSED  : " + result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("SKIPPED : " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("FAILED  : " + result.getName());
		System.out.println("REASON  : " + result.getThrowable().getMessage());

		Object testClass = result.getInstance();
		if (!(testClass instanceof BaseTest)) {
			return;
		}
		WebDriver driver = ((BaseTest) testClass).driver;
		if (driver == null) {
			return;
		}

		try {
			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Path folder = Path.of("screenshots");
			Files.createDirectories(folder);
			Path target = folder.resolve(result.getName() + "_" + System.currentTimeMillis() + ".png");
			Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
			System.out.println("Screenshot saved: " + target.toAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}