package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepkg.DateHandles;

public class DateHandlesTest {
	WebDriver driver;
	@BeforeTest
	public void openbrowser() {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		driver=new ChromeDriver(opt);
	}
	@BeforeMethod
	public void openurl() {
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	}
	@Test
	public void fillform() throws Exception {
		DateHandles ob=new DateHandles(driver);
		
		ob.fillform();
		ob.selectCountry("Germany");
		ob.buttonVerify();
		ob.titleverify();
		//ob.verifyLinks();
		
	}

}
