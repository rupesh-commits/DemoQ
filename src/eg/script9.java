package eg;

import java.net.http.WebSocketHandshakeException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script9 {
	
	public static void main(String[] args) throws InterruptedException {
		

		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/datePick");
		
		Thread.sleep(2000);
		
		WebElement d_date_pic = driver.findElement(By.xpath("//input[@placeholder='Select A Date']"));
		d_date_pic.click();
		d_date_pic.sendKeys("08/05/2026");
		
		Thread.sleep(2000);
		
		driver.close();
	}

}
