package eg;

import java.net.http.WebSocketHandshakeException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoapps.qspiders.com/ui/button");
		
		Thread.sleep(2000);
		
		WebElement btn = driver.findElement(By.xpath("//button[text()='Yes']"));
		btn.click();
		
		Thread.sleep(2000);
		
		driver.close();
	}

}
