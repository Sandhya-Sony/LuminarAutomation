package pagepkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class AlertHandling {
	WebDriver driver;
	
	By salert=By.id("alertBtn");
	By calert=By.id("confirmBtn");
	By palert=By.id("promptBtn");
	
	
	
	public AlertHandling(WebDriver driver) {
		this.driver=driver;
	}

	public void alertSection() {
		
		driver.findElement(salert).click();
		driver.switchTo().alert().accept();
		
		driver.findElement(calert).click();
		Alert a=driver.switchTo().alert();
		String actualText=a.getText();
		if(actualText.equalsIgnoreCase("Press a button!")) {
			a.accept();
		}else {
			a.dismiss();
		}
		
		
		driver.findElement(palert).click();
		a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.sendKeys("sandhya");
		a.accept();
		
		
	}
}
