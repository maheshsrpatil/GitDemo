package RealiOSDevice.automation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class iOSBasics extends RealiOSDeviceBasecls{
	
	@Test
	public void IOSBasicsTest() {
		driver.findElement(AppiumBy.accessibilityId("Alert Views")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Text Entry\"`]")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeCell")).sendKeys("Hello");
		driver.findElement(AppiumBy.accessibilityId("OK")).click();
		driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND label BEGINSWITH[c] 'Confirm'")).click();
		String message=driver.findElement(AppiumBy.iOSNsPredicateString("label BEGINSWITH[c] 'A message'")).getText();
		System.out.println(message);
		driver.findElement(AppiumBy.iOSNsPredicateString("label=='Confirm'")).click();
		
	}

}
