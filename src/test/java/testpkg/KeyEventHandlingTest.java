package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepkg.DateHandles;
import pagepkg.KeyEventsHandling;

public class KeyEventHandlingTest {
	
	WebDriver driver;
	@BeforeTest
	public void openbrowser() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void openurl() {
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	}
	@Test
	public void keyActions() throws Exception {
		KeyEventsHandling ob=new KeyEventsHandling(driver);
		
		ob.copypaste();
		ob.dragannddrop();
		ob.doubleclickevent();
		ob.fileupload();
		ob.mousehoverevent();
		ob.tabswitch();
		
	}

	

}
