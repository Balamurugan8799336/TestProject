package Java_Pratics;


import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class selenium_login {
	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64");
	    WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
		WebElement username = driver.findElement(By.xpath("//input[@name='email']"));
		username.sendKeys("Bala");
		WebElement password = driver.findElement(By.xpath("//label[text()='Password']"));
		String fieldname = password.getText();
		System.out.println(fieldname);
		
		
		
	}

}