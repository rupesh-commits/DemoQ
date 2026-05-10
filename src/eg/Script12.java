package eg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Script12 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver  =  new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/clickHold");
		
		
		WebElement box = driver.findElement(By.id("circle"));
		
		Actions act = new Actions(driver);
		
		act.clickAndHold(box).perform();
		
		Thread.sleep(2000);
		
	}

}
