package RealiOSDevice.automation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class IOSDragnSwipe extends RealiOSDeviceBasecls{
	@Test
	public void IOSSwipeTest() throws InterruptedException {
	
	//Launching app using bundleId
	Map<String,String> paras=new HashMap<String, String>();
	paras.put("bundleId", "com.apple.mobileslideshow");
	driver.executeScript("mobile:launchApp", paras);
	
	//Drag based on x and y coordinates
	WebElement ele = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`name == \"all_photos_grid\"`]"));
	Map<String, Object> params = new HashMap<>();
	params.put("duration", 1.0); // seconds to hold before moving
	params.put("elementId", ((RemoteWebElement) ele).getId());
	// Starting point relative to element
	params.put("fromX", 188); 
	params.put("fromY", 246);
	// Ending point relative to element
	params.put("toX", 222);
	params.put("toY", 439);
	driver.executeScript("mobile:dragFromToForDuration", params);
	
	
	List<WebElement> photos = driver.findElements(AppiumBy.iOSNsPredicateString("name == 'PXGGridLayout-Info' AND label BEGINSWITH 'Photo'"));
		System.out.println("Total photos on screen: " + photos.size());
		//Thread.sleep(2000);
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == \"PXGGridLayout-Info\"`][1]")).click();
		//Thread.sleep(2000);
		for(int i=0;i<photos.size();i++) {
			//Printing timestamp
			System.out.println(driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeImage'")).getAttribute("name"));
			Map<String, Object> param1=new HashMap<String,Object>();
			param1.put("direction", "left");
			driver.executeScript("mobile:swipe", param1);
		}
		driver.navigate().back();
		Thread.sleep(2000);
		

	}

}
