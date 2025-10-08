package RealiOSDevice.automation;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSScroll extends RealiOSDeviceBasecls{
	
	@Test
	public void IOSScrollTest() throws InterruptedException {
		WebElement ele1 =driver.findElement(AppiumBy.accessibilityId("Web View"));
		Map<String,Object> param=new HashMap<>();
		param.put("direction", "down");
		param.put("element", ((RemoteWebElement)ele1).getId());
		
		driver.executeScript("mobile:scroll", param);
		driver.findElement(AppiumBy.accessibilityId("Web View")).click();
		driver.findElement(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"UIKitCatalog\"]")).click();
		Thread.sleep(2000);
	
		driver.findElement(AppiumBy.accessibilityId("Picker View")).click();
		driver.findElement(AppiumBy.accessibilityId("Red color component value")).sendKeys("80");
		driver.findElement(AppiumBy.accessibilityId("Green color component value")).sendKeys("220");
		
		driver.findElement(AppiumBy.iOSNsPredicateString("label=='Blue color component value'")).sendKeys("105");
		
		String number=driver.findElement(AppiumBy.iOSNsPredicateString("label=='Blue color component value'")).getText();
		Assert.assertEquals(number, "105");
		
	}

}
