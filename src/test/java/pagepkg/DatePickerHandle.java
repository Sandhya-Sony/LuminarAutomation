package pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DatePickerHandle {

	WebDriver driver;
	
	public DatePickerHandle(WebDriver driver) {
		this.driver = driver;
	}

	public void datepick() {
		driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();

		while (true) {
			WebElement month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]"));
			String mon = month.getText();
			if (mon.equalsIgnoreCase("November")) {
				month.click();
				break;
			} else {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			}

		}

		List<WebElement> li = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for (WebElement lis : li) {
			if (lis.getText().equalsIgnoreCase("21")) {
				lis.click();
				break;
			}
		}

	}

}
