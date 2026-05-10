package eg;

import java.io.File;
import java.io.IOException;
import java.net.http.WebSocketHandshakeException;
import java.time.Duration;

import org.checkerframework.checker.units.qual.h;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class script21 {

	public static void main(String[] args) throws IOException {

ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
				

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/toggle");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// 
		TakesScreenshot take_ss = (TakesScreenshot) driver;
		
		File src = take_ss.getScreenshotAs(OutputType.FILE);
		
		File desc = new File("C:\\Users\\rupes\\eclipse-workspace\\demoQwebApp\\src\\eg\\ss\\Demo_Q1_Home.png");
		
        FileHandler.copy(src,desc);

		        System.out.println("done");
		    }
		}


