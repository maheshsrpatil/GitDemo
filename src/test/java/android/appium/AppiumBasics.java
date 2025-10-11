package android.appium;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;


public class AppiumBasics extends Basecls {
    
    @Test
    public void AppiumTest() throws MalformedURLException, URISyntaxException {
        
      
    
        driver.findElement(AppiumBy.accessibilityId("Preference")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"3. Preference dependencies\"]\n"
        		+ "")).click();
        
        driver.findElement(By.id("android:id/checkbox")).click();
        driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
        driver.findElement(By.id("android:id/edit")).sendKeys("Appium Automation");
        driver.findElement(By.id("android:id/edit")).click();
        String title=driver.findElement(By.id("android:id/alertTitle")).getText();
        Assert.assertEquals(title, "WiFi settings");
        System.out.println("gitlearning1+");
        System.out.println("gitlearning2+");
        System.out.println("gitlearning3+");
        System.out.println("gitlearning4+");
        System.out.println("gitlearning5+");
        System.out.println("gitlearning6+");
        System.out.println("gitlearning7+");
        System.out.println("gitlearning8+");
        
    }
}
