package android.appium;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class ecommercetcexe2 extends Basecls{
	@Test
	public void Fillform() throws InterruptedException{
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mahi");
		driver.hideKeyboard();
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"))"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		
	driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
	driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
	
		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(3000);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text", "Cart"));
		
		List<WebElement> productprice=driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
		int count =productprice.size();
		double totalsum=0;

		for(int i=0;i<count;i++) {
			String amountstring=productprice.get(i).getText();
			Double price=getFormattedAmount(amountstring);
			totalsum=totalsum+price;
			
		}
		String displaysum=driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
		Double displayFormattedsum=getFormattedAmount(displaysum);
		Assert.assertEquals(totalsum, displayFormattedsum);
		
		
		WebElement ele=driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
		longpress(ele);
		driver.findElement(By.id("android:id/button1")).click();
		driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
		driver.findElement(AppiumBy.className("android.widget.Button")).click();
		Thread.sleep(5000);
	
		Set<String> contexts=driver.getContextHandles();
		for(String contextname: contexts) {
			System.out.println(contextname);
		}
		driver.context("WEBVIEW_com.androidsample.generalstore");
			driver.findElement(By.name("q")).sendKeys("qtek Bidar");
			driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
			driver.pressKey(new KeyEvent(AndroidKey.BACK));
			driver.context("NATIVE_APP");
			
		
	}

}
