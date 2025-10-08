package android.appium;


import org.testng.annotations.Test;



import io.appium.java_client.AppiumBy;

public class scrollcls extends Basecls{
	
	@Test
	public void scrto() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"webview\"));"));
		
		Scrollto();
		
	}

}
