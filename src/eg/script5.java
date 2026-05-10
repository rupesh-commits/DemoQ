package eg;

import java.lang.module.FindException;
import java.net.http.WebSocketHandshakeException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script5 {
	
	public static void main(String[] args) throws InterruptedException {
		

		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://demoapps.qspiders.com/ui/radio");
		
		Thread.sleep(2000);
		
		WebElement payment = driver.findElement(By.xpath("//input[@id='attended_a']"));
		payment.click();
		Thread.sleep(2000);

		WebElement order_deliver = driver.findElement(By.xpath("//input[@id='willin_b']"));
		order_deliver.click();
		Thread.sleep(2000);
		
		
		WebElement contiue_btn = driver.findElement(By.xpath("//button[@id='btn']"));
		contiue_btn.click();
		
		driver.close();
		
		
		
		
	}

}
