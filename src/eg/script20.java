package eg;

import java.time.Duration;

import org.checkerframework.checker.units.qual.t;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script20 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/timePick");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		WebElement  time = driver.findElement(By.xpath("//input[@placeholder='hh:mm aa']"));
		time.click();
		time.sendKeys("11:00 AM");
		
		Thread.sleep(2000);

		driver.close();
	}

}
