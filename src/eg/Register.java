package eg;

import java.net.SocketException;
import java.nio.Buffer;
import java.time.Duration;

import org.checkerframework.checker.units.qual.m;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register {

	public static void main(String[] args) throws InterruptedException , SocketException{

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demoapps.qspiders.com/ui");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("abc");

		Thread.sleep(2000);

		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("Abc124@gmail.com");

		Thread.sleep(2000);

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("Abcd@1234");

		Thread.sleep(2000);
		WebElement reg_btn = driver.findElement(By.xpath("//button[text()='Register']"));
		reg_btn.click();

		driver.close();

	}

}
