package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepkg.DateHandles;
import pagepkg.DatePickerHandle;

public class DatePickHandleTest {
	WebDriver driver;
	@BeforeTest
	public void browseropen() {
		
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlopen() {
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
	}
	
	@Test
	public void datepickhandling() {
		
		DatePickerHandle ob=new DatePickerHandle(driver);
		ob.datepick();
		
	}

}
