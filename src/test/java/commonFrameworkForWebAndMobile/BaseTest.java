package commonFrameworkForWebAndMobile;

import java.net.MalformedURLException;

import org.testng.annotations.BeforeSuite;

public class BaseTest {
	
	@BeforeSuite
	public void setup() throws MalformedURLException {
		String platform = System.getProperty("platform", "chrome");
		DriverManager.setDriver(platform);
	}

}
