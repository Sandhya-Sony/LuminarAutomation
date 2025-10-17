package testpkg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pagepkg.AlertHandling;
import pagepkg.Screenshot;
import pagepkg.SelectHandliling;

public class ScreenshotTest {
	WebDriver driver;
	//@Parameters("browser")
	@BeforeTest
/*	public void openbrowser(String browsertype) {
		if(browsertype.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
		}else if(browsertype.equalsIgnoreCase("edge")){
			driver=new EdgeDriver();
			
		}else {  
			driver=new FirefoxDriver();
		}
		
		
	}*/
	public void openbrowser() {
		driver=new ChromeDriver();
	}
	
	@BeforeMethod
	public void openurl() {
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	}
	@Test
	public void screen() throws Exception {
		Screenshot ob=new Screenshot(driver);
		ob.screenmethod();
		ob.scrolldown();
		
		AlertHandling tk=new AlertHandling(driver);
		tk.alertSection();
		
		SelectHandliling sk=new SelectHandliling(driver);
		sk.checking();
		sk.datepicking();
		
		
		
	}

}
