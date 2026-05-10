package eg;

import java.time.Duration;

import org.checkerframework.checker.units.qual.t;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class script6 {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/slider");

		Thread.sleep(2000);
		

       
        WebElement slider = driver.findElement(
                By.xpath("//input[@type='range']")
        );

        Actions actions = new Actions(driver);

       
        actions.dragAndDropBy(slider, 600, 0).perform();
		
        
        Thread.sleep(2000);
		driver.close();
		
	}
}
