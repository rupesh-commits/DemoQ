package eg;

import java.time.Duration;
import java.util.List;

import javax.swing.text.StyledEditorKit.ForegroundAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class script18 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/ecommerce");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		List<WebElement> mobile_brand = driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (WebElement webElement : mobile_brand) {
			mobile_brand = driver.findElements(By.xpath("//input[@type='checkbox']"));
			webElement.click();
			Thread.sleep(300);

		}

	}

}
