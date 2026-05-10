package eg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Script13 {

	public static void main(String[] args) {

		ChromeOptions opt = new ChromeOptions();

		opt.addArguments("disable-notifications");

		ChromeDriver driver = new ChromeDriver(opt);

		driver.get("https://demoapps.qspiders.com/ui/browserNot");
		
	
	}

}
