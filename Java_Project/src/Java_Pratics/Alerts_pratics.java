package Java_Pratics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_pratics {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		
		WebElement SimpleAlert = driver.findElement(By.xpath("//button[text()='Alert']"));
		SimpleAlert.click();
		Alert alert=driver.switchTo().alert();
		Thread.sleep(10000);
		alert.accept();
		driver.findElement(By.xpath("(//button[text()='Click Me'])[1]")).click();
		Thread.sleep(20000);
		alert.accept();
		WebElement prmt = driver.findElement(By.xpath("(//button[text()='Click Me'])[3]"));
		prmt.click();
		Thread.sleep(10000);
		alert.sendKeys("Bala");
		alert.accept();
		
		
	}
	

}
