package android.appium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class mobilebrowserautomation extends BrowserBasecls2 {

	@Test
	public void browserautomation() throws InterruptedException {
		//driver.get("https://google.com");
		//driver.findElement(By.name("q")).sendKeys("qtek Bidar");
		//driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		
		driver.get("https://rahulshettyacademy.com/part-time-jobs");
		driver.findElement(By.xpath("//button[@class=\"navbar-toggle\"]")).click();
		Thread.sleep(4000);
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,1000)", "");
		driver.findElement(By.xpath("//a[text()='JOIN NOW']")).click();
	

		
		
	}
}
