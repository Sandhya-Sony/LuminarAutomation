package pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SelectHandliling {

	By maleradio = By.id("male");
	By feradio = By.id("female");
	By check = By.id("sunday");

	WebDriver driver;

	public SelectHandliling(WebDriver driver) {
		this.driver = driver;
	}

	public void checking() {

		WebElement text = driver.findElement(maleradio);
		if (text.getAttribute("value").equalsIgnoreCase("male")) {
			if (text.isSelected()) {
				System.out.println("male selected");
			} else {
				System.out.println("not selected");
			}

		}
		WebElement text2 = driver.findElement(maleradio);
		if (text2.getAttribute("value").equalsIgnoreCase("female")) {
			if (text2.isSelected()) {
				System.out.println("female selected");
			} else {
				System.out.println("not selected");
			}

		}

		boolean a = driver.findElement(check).isSelected();
		if (a) {
			System.out.println("selected");
		} else {
			System.out.println("not selected");
		}
	}
	
	public void datepicking() {
		
		
		driver.findElement(By.id("datepicker")).click();
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[5]/a")).click();
		
		driver.findElement(By.id("txtDate")).click();
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[5]/a")).click();

	}
	
	
	}
	
	


