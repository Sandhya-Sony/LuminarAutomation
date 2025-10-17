package pagepkg;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class DateHandles {

	WebDriver driver;
	By sname = By.id("name");
	By semail = By.id("email");
	By sphone = By.id("phone");
	By countryDropdown=By.id("country");

	public DateHandles(WebDriver driver) {

		this.driver = driver;

	}
	
	
	public void titleverify() {
		String a=driver.getTitle();
		if (a.equalsIgnoreCase("dummy")) {
			System.out.println("pass");
		}else {
			System.out.println("not pass");
		}
		
		String actualText=driver.getPageSource();
		if(actualText.contains("dummy")) {
			System.out.println("Passed");
		}else {
			System.out.println("failed");
		}
		
	}

	public void fillform() {
		driver.findElement(sname).sendKeys("sandhya");
		driver.findElement(semail).sendKeys("email.com");
		driver.findElement(sphone).sendKeys("456123789");
		driver.findElement(By.xpath("//*[@id=\"textarea\"]")).sendKeys("abx cilla");
		WebElement a = driver.findElement(By.id("female"));
		driver.findElement(By.id("monday")).click();
		driver.findElement(By.id("friday")).click();

		if (a.getAttribute("value").equalsIgnoreCase("Female")) {
			System.out.println("pass");

		} else {
			System.out.println("failed");
		}
		driver.findElement(By.id("male")).click();

		WebElement img = driver
				.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[1]/a/img"));
		boolean im = img.isDisplayed();
		if (im) {
			System.out.println("displayed");
		} else {
			System.out.println("not displayed");
		}

		boolean rd = (driver.findElement(By.id("male"))).isSelected();
		if (rd) {
			System.out.println("selected");
		} else {
			System.out.println("not selected");
		}

	}

	public void verifyLinks() throws Exception {

		List<WebElement> li = driver.findElements(By.tagName("a"));

		for (WebElement l : li) {
			String link = l.getAttribute("href");
			System.out.println(l.getText());
			
			

			Verify(link);

		}

	}

	private void Verify(String link) throws Exception {
		URL ob = new URL(link);
		HttpURLConnection con = (HttpURLConnection) ob.openConnection();
		int response = con.getResponseCode();
		if (response == 200) {
			System.out.println("pass");
		} else if (response == 400) {
			System.out.println("broken");
		} else {
			System.out.println("other response");
		}

	}

	 public void selectCountry(String countryName) throws Exception {
		 
		 Thread.sleep(2000); // wait for 2 seconds before interacting
		 WebElement ele = driver.findElement(By.id("country"));
		 Select countryDropdown = new Select(ele);
		 countryDropdown.selectByVisibleText("Germany");
		 System.out.println("Selected country: " + countryDropdown.getFirstSelectedOption().getText());
		 List<WebElement> li =countryDropdown.getOptions();
		 System.out.println(li.size()); 
		 

	 }
	 
	 public void buttonVerify() {
		 
		
		 WebElement e= driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[8]/button"));
	    String text= e.getText();
	    System.out.println("assert result");
	    Assert.assertEquals(text, "Submit");
	 
	 }
	 
	 
}
