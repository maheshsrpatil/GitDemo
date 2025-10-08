package practice;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class appiumpracticecls extends Basepracticecls {
	
	@Test
	public void performaction() {
		driver1.findElement(AppiumBy.accessibilityId("Preference")).click();
		
	}

}
