package commonFrameworkForWebAndMobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrowserLogin implements Login {
	private static WebDriver driver = (WebDriver) DriverManager.getDriver();
	
//	public BrowserLogin(WebDriver driver) {
//		this.driver = driver;
//	}

	@Override
	public void login() {
		// TODO Auto-generated method stub
		driver.findElement(By.id("username")).sendKeys("yuva");
		
	}

}
