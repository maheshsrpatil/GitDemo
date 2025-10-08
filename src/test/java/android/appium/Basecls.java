package android.appium;
import java.io.File;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Basecls {
	
	public AppiumDriverLocalService service;
	public AndroidDriver driver;
	
	@BeforeClass

	public void configure(){
		service = new AppiumServiceBuilder()
    		    .withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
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

        // Set capabilities
        UiAutomator2Options option = new UiAutomator2Options();
        option.setDeviceName("MahiDevice API 36");
        option.setChromedriverExecutable("/Users/maheshpatil/Documents/chromedriver1/chrome");
        //option.setCapability("chromedriverExecutableDir", "/Users/maheshpatil/Documents/chromedrivers");

       // option.setApp("/Users/maheshpatil/eclipse-workspace/appium/src/test/java/resources/ApiDemos-debug.apk");
        option.setApp("/Users/maheshpatil/eclipse-workspace/appium/src/test/java/resources/General-Store.apk");

        // Start driver
       driver = new AndroidDriver(service.getUrl(), option);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //System.out.println("Appium server started at: " + service.getUrl())
	}
	
	public void longpress(WebElement ele) {
	//Javascript for long press
			((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
	}
	
	public Double getFormattedAmount(String amount) {
		Double price=Double.parseDouble(amount.substring(1));
		return price;
	}
	
	public void Scrollto() {
	Boolean bol;
	do {
	bol=(boolean)((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 3.0
		));
	}while(bol);
	}
	@AfterClass
	public void teardown() {
		
        driver.quit();
        service.stop(); // Stop the server
	}
}
