package eg;

import java.time.Duration;

import org.checkerframework.checker.units.qual.min;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script16 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement mult_value = driver.findElement(By.xpath("//li[text()='Multiline Text Area']"))
;		mult_value.click();
		
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("abc"+Keys.TAB);

		Thread.sleep(2000);

		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("Awkwobc124@gmail.com"+Keys.TAB);

		Thread.sleep(2000);

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("Abcd@12qlqpi34"+Keys.TAB);

		Thread.sleep(2000);
		WebElement reg_btn = driver.findElement(By.xpath("//button[text()='Register']"));
		reg_btn.click();

	}

}
