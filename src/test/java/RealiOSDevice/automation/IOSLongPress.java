package RealiOSDevice.automation;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;


public class IOSLongPress extends RealiOSDeviceBasecls {

	@Test
	public void IOSLongPressTest() {
		
		driver.findElement(AppiumBy.accessibilityId("StepperViewController")).click();
		WebElement ele=driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name=='Increment'`][3]"));
		Map<String, Object> para=new HashMap<>();
		para.put("element", ((RemoteWebElement)ele).getId());
		para.put("duration", 5);
		driver.executeScript("mobile:touchAndHold", para);
	}

}
