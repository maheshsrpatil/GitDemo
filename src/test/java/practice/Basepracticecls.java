package practice;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Map;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;


public class Basepracticecls {
	
	public AndroidDriver driver1;
	
	public AppiumDriverLocalService service;
	
	@BeforeClass
	public void config() throws MalformedURLException, URISyntaxException {
		
	UiAutomator2Options cap;cap=new UiAutomator2Options();
	cap.setDeviceName("MahiDevice API 36");
	cap.setApp("/Users/maheshpatil/eclipse-workspace/appium/src/test/java/resources/ApiDemos-debug.apk");
	
	service = new AppiumServiceBuilder().withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
		    .withIPAddress("127.0.0.1")
		    .usingPort(4723) // <- change here
		    .withTimeout(Duration.ofSeconds(60))
		    .withEnvironment(Map.of(
		        "ANDROID_HOME", "/Users/maheshpatil/Library/Android/sdk",
		        "ANDROID_SDK_ROOT", "/Users/maheshpatil/Library/Android/sdk",
		        "PATH", System.getenv("PATH")
		    ))
		    .build();
	service.start();
	
	driver1=new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), cap);
	}
	
	@AfterClass
	public void teardown() {
		driver1.quit();
		service.stop();
	}

}
