package eg;

import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.internal.WebElementToJsonConverter;

public class script15 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui/mouseHover/rating");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//		WebElement img = driver.findElement(By.xpath("//input[type='radio'][4]"));
//		img.click();
//		Thread.sleep(2000);

		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN);

		Thread.sleep(1000);

		WebElement desc = driver.findElement(By.xpath("//textarea[@placeholder='Description']"));
		desc.sendKeys("asihqfg0183gf0183r80");

		Thread.sleep(2000);

		WebElement btn = driver.findElement(By.xpath("//button[text()='Submit']"));
		btn.click();
	}

}
