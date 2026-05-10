package eg;

import java.awt.RenderingHints.Key;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script4 {
	
	public static void main(String[] args) {
		
	
	ChromeDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	
	driver.get("https://demoapps.qspiders.com/ui/link");
	
	
	WebElement elect = driver.findElement(By.linkText("Men"));
	elect.sendKeys(Keys.CONTROL ,Keys.ENTER);
	

	//link.sendKeys(Keys.CONTROL + Keys.ENTER);
	

}
}