package iOS.automation;

import java.io.File;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class iOSBasecls {

    public AppiumDriverLocalService service;
    public IOSDriver driver;  // ✅ Correct type for iOS

    @BeforeClass
    public void configure() {
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        service.start();

        XCUITestOptions options = new XCUITestOptions();
        options.setAutomationName("XCUITest");
       
        options.setDeviceName("iPhone 16 Pro Max"); // ✅ Must match simctl list exactly
        options.setPlatformVersion("18.6");
        options.setCapability("app", "/Users/maheshpatil/Library/Developer/Xcode/DerivedData/UIKitCatalog-fzxobwaysfabslfcwehssesurmin/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");

       options.setApp("/Users/maheshpatil/Library/Developer/Xcode/DerivedData/UIKitCatalog-fzxobwaysfabslfcwehssesurmin/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
        options.setUseNewWDA(false);  // re-use existing WDA
        options.setShouldTerminateApp(false); // keep app running between sessions
        options.setWdaLaunchTimeout(Duration.ofSeconds(300)); // longer launch time
        options.setWdaConnectionTimeout(Duration.ofSeconds(300));
       

        options.setNoReset(true); // don’t reset app data
        options.setFullReset(false); // d 

        driver = new IOSDriver(service.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            // Replace with your actual app package
            driver.terminateApp("com.apple.mobileslideshow"); 
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
        }
}
