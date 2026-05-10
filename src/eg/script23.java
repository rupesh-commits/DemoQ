package eg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class script23 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/fileUpload/drag");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement textarea = driver.findElement(By.xpath("//input[@type='file']"));
		textarea.sendKeys("C:\\Users\\rupes\\Downloads\\mytextfile.txt");

		Thread.sleep(2000);

		WebElement fileupload = driver.findElement(By.id("fileInput"));

		Thread.sleep(2000);

		Actions act = new Actions(driver);
		act.dragAndDrop(textarea, fileupload).perform();
		Thread.sleep(2000);
		
		System.out.println("Uplod");
		driver.close();

	}

}
