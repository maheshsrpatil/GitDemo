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

public class BrowserBasecls2 {
	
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
        option.setChromedriverExecutable("/Users/maheshpatil/Documents/chromedriver1/chromedriver");
        option.setCapability("browserName", "chrome");
        
        // Start driver
       driver = new AndroidDriver(service.getUrl(), option);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //System.out.println("Appium server started at: " + service.getUrl())
	}
	
	
	
	public Double getFormattedAmount(String amount) {
		Double price=Double.parseDouble(amount.substring(1));
		return price;
	}
	
	@AfterClass
	public void teardown() {
		
        driver.quit();
        service.stop(); // Stop the server
	}
}
