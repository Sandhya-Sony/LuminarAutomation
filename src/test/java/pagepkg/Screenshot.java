package pagepkg;

import java.awt.Window;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	WebDriver driver;

	public Screenshot(WebDriver driver) {
		this.driver = driver;
	}
	
	public void screenmethod() throws IOException {
		driver.manage().window().maximize();
		File screen=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screen,new File("C:\\Users\\sandh\\OneDrive\\Desktop\\luminar exam\\newscreen.png"));
		
		
		WebElement ele=driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[8]"));
		File second=ele.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(second,new File("C:\\Users\\sandh\\OneDrive\\Desktop\\luminar exam\\secondscreen.png"));
		FileHandler.copy(second,new File("./ScreenShot\\secondscreen.png"));
	}
	
	public void scrolldown() {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)", null);
		//js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.xpath("//*[@id=\"Attribution1\"]/div[1]/a[2]")));
		//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		driver.findElement(By.xpath("//*[@id=\\\"Attribution1\\\"]/div[1]/a[2]")).click();
	}
	

}
