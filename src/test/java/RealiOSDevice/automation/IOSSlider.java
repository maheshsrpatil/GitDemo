package RealiOSDevice.automation;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSSlider extends RealiOSDeviceBasecls {
	
	@Test
	public void IOSSliderTest() throws InterruptedException {
		driver.findElement(AppiumBy.accessibilityId("Sliders")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == \"42%\"`]")).sendKeys("0%");
		Thread.sleep(2000);
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == \"0%\"`]")).sendKeys("1%");

	}

}
