package Java_Pratics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StringDuplicate {
	public static void main(String[] args) {
		System.setProperty("webdriver.chromr.driver", "C:\\Users\\admin\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("bbbb");
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys("8484");
		
		WebElement login=driver.findElement(By.name("login"));
		login.click();
		
		WebElement errormsg = driver.findElement(By.xpath("//div[@class='_9ay7']"));
		String s=errormsg.getText();
		System.out.println(s);
		
		if(errormsg.equals(s)) {
			System.out.println("valid error message");
		}
		else {
			System.out.println("Invalid error message");
		}
	}
	 }