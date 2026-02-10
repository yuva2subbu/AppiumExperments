package commonFrameworkForWebAndMobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.appium.java_client.AppiumDriver;

public class AndroidLogin implements Login{

	private static ThreadLocal<WebDriver> driver = DriverManager.getDriver();
	
//	public AndroidLogin(ThreadLocal<WebDriver> driver) {
//		this.driver = driver;
//	}

	@Override
	public void login() {
		// TODO Auto-generated method stub
		((WebDriver) driver).findElement(By.id("username")).sendKeys("yuva");
		
	}

}
