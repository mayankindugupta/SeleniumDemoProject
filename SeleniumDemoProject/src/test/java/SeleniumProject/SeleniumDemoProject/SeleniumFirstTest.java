package SeleniumProject.SeleniumDemoProject;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

public class SeleniumFirstTest {

	@Test
	public void testApp() {
		System.setProperty("webdriver.chrome.driver",
				"/Users/mayank.gupta/eclipse-workspace/SeleniumDemoProject/src/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");

		driver.getTitle();
		System.out.println();
	}
}
