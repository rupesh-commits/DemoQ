package eg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class script7 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/dropdown");

		Thread.sleep(2000);

		WebElement phone = driver.findElement(By.id("phone"));
		phone.sendKeys("937089782");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement rd_btn = driver.findElement(By.id("male"));
		rd_btn.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement coutry = driver.findElement(By.id("select3"));

		Select select = new Select(coutry);
		select.selectByVisibleText("India");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement state = driver.findElement(By.id("select5"));

		Select select2 = new Select(state);
		select2.selectByIndex(1);

		Thread.sleep(2000);

		WebElement btn = driver.findElement(By.id("continuebtn"));
		btn.click();

		Thread.sleep(2000);

		driver.close();

	}

}
