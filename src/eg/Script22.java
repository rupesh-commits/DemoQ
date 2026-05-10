package eg;

import java.net.http.WebSocketHandshakeException;
import java.time.Duration;

import org.checkerframework.checker.units.qual.t;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script22 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/download");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement textarea = driver.findElement(By.id("writeArea"));
		textarea.sendKeys("qlfihi;qfhqf1fq");

		Thread.sleep(2000);

		WebElement filename = driver.findElement(By.id("fileName"));
		filename.sendKeys("demo.txt");

		Thread.sleep(2000);
		WebElement btn = driver.findElement(By.id("downloadButton"));
		btn.click();

		Thread.sleep(2000);

		driver.close();

	}

}
