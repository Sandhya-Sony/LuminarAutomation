package pagepkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import net.bytebuddy.asm.Advice.Enter;

public class KeyEventsHandling {
	WebDriver driver;

	By input1 = By.id("input1");
	By input2 = By.id("input2");

	public KeyEventsHandling(WebDriver driver) {
		this.driver = driver;

	}

	public void copypaste() {
		
	WebElement text1=driver.findElement(input1);
	text1.sendKeys("sandhya");
	WebElement text2=driver.findElement(input2);
	Actions ob=new Actions(driver);
	ob.keyDown(text1,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
	ob.keyDown(text1, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	ob.sendKeys(text2, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
	ob.perform();
	
	System.out.println("done copypaste");
	
	
	
	

	}

	public void dragannddrop() {
		WebElement dr=driver.findElement(By.id("draggable"));
		WebElement dp=driver.findElement(By.id("droppable"));
		Actions ac=new Actions(driver);
		ac.dragAndDrop(dr, dp);
		ac.perform();
		if(dp.getText().equalsIgnoreCase("Dropped!")){
			System.out.println("dropped successfully");
		}else {
			System.out.println("unsuccessfull");
		}
		System.out.println("done drag and drop");
	}

	public void fileupload() throws Exception {
		
	JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.xpath("//*[@id=\"singleFileForm\"]/button")));
		
		/*driver.findElement(By.xpath("//*[@id=\"singleFileInput\"]")).click();
		fileUploadMethod("C:\\Users\\sandh\\OneDrive\\Desktop\\nithin-may.pdf");
		
		WebElement dr=driver.findElement(By.xpath("//*[@id=\"singleFileForm\"]/button"));
		dr.click();*/
		
		driver.findElement(By.xpath("//*[@id=\"singleFileInput\"]")).sendKeys("C:\\Users\\sandh\\OneDrive\\Desktop\\nithin-may.pdf");
		WebElement dr=driver.findElement(By.xpath("//*[@id=\"singleFileForm\"]/button"));
		dr.click();
		
		System.out.println("done file upload");
		

	}
	
	private void fileUploadMethod(String p) throws Exception {
		StringSelection str=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		Robot rob=new Robot();
		rob.delay(3000);
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		
	}

	public void doubleclickevent() {
		
		
		WebElement dc=driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
		Actions act=new Actions(driver);
		act.doubleClick(dc);
		act.perform();
		
		System.out.println("done double click");

	}
	
	public void mousehoverevent() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement mo=driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button"));
		Actions act=new Actions(driver);
		act.moveToElement(mo).perform();
		driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/div/a[1]")).click();
		
		System.out.println("done mousehover");
	}
	
	public void tabswitch() {
		
		String parentTab=driver.getWindowHandle();
		driver.findElement(By.xpath("//*[@id=\"HTML4\"]/div[1]/button")).click();
		Set<String>otherTabs=driver.getWindowHandles();
		
		for(String childtab:otherTabs) {
			
			if(!parentTab.equalsIgnoreCase(childtab)) {
				driver.switchTo().window(childtab);
				driver.findElement(By.name("q")).sendKeys(" Basic Database Validation",Keys.ENTER);
				driver.close();
			}
		}
		driver.switchTo().window(parentTab);
		
		System.out.println("done tab switch");
		
	}
	
	

}
