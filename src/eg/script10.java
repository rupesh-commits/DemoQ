package eg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class script10 {
	
	public static void main(String[] args) throws InterruptedException {

	

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoapps.qspiders.com/ui/scroll");

        Thread.sleep(2000);

        // Parent window
        String parent = driver.getWindowHandle();

        // Open new tab
        WebElement new_tab = driver.findElement(By.partialLinkText("Open In New Tab"));
        new_tab.click();

    
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }

        Thread.sleep(2000);

        Actions act = new Actions(driver);

        WebElement element = driver.findElement(By.xpath("//h1"));

        act.scrollToElement(element).perform();
    
}
		
		
		
	}


