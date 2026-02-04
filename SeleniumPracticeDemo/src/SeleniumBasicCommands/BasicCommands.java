package SeleniumBasicCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicCommands {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/rahmane/OneDrive%20-%20Capgemini/Documents/SeleniumConfig/OfflineWebsiteForSelenium/OfflineWebsite/index.html");
		driver.manage().window().maximize();
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("kiran@gmail.com");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("123456");
		Thread.sleep(2000);
		WebElement SignUp = driver.findElement(By.xpath("//button[@type='submit']"));
		SignUp.click();
		Thread.sleep(5000);
		
		WebElement users = driver.findElement(By.xpath("//span[text()='Users']"));
		users.click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		
		//driver.findElement(By.xpath("//span[text()='Logout']")).click();
	}

}
