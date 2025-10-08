package android.appium;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;



import io.appium.java_client.AppiumBy;


public class longprsclass extends Basecls {
	
	@Test
	public void lngprscl() throws InterruptedException{
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement ele=driver.findElement(By.xpath("//android.widget.TextView[@text=\"People Names\"]"));
		longpress(ele);
		String val=driver.findElement(By.id("android:id/title")).getText();
		Thread.sleep(2000);
		Assert.assertEquals("Sample menu", val);
		Assert.assertTrue(driver.findElement(By.id("android:id/title")).isDisplayed());
	}
	
	
	

}
