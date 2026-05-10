package eg;

import java.awt.event.ActionEvent;
import java.net.http.WebSocketHandshakeException;
import java.time.Duration;

import javax.print.attribute.standard.JobHoldUntil;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class script19 {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/datePick/iconstrigger");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		WebElement calendar = driver.findElement(By.xpath("//div[@class='react-datepicker__tab-loop']"));
		calendar.click();
		
		WebElement date  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='25']")));
		date.click();

	}

}
