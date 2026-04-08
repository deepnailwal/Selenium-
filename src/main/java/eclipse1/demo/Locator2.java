package eclipse1.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locator2 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		driver.findElement(By.xpath("//input[@id='inputUsername']")).sendKeys("Deep Nailwal");
		driver.findElement(By.xpath("//input[contains(@name,'input')]")).sendKeys("Deep@deep");
//		driver.findElement(By.xpath("//button[@class='signInBtn']")).click();
//		1st Q-> why error in above and why not in below 
		
		driver.findElement(By.className("signInBtn")).click();
		String s1="Deep Nailwal";
		Assert.assertEquals(s1, "Deep Nailwal");
		System.out.println("Everything is under control");
		driver.quit();
	}

}
