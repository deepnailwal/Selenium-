package eclipse1.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class waits {

	public static void main(String[] args) {

// --> Waits are mechanisms in Selenium that delay the execution of a script until a specific condition is satisfied or a 
//     maximum time limit is reached.
		
//	Types of waits are :-
//	(1)	Implicit -> Applies globally to all elements.
//					Selenium will wait for a specified time before throwing an exception.
//					It keeps checking for the element until time expires. 

//	(2) Explicit -> Applies to a specific element or condition.
//					Waits until a certain condition is met (like visibility, clickable, etc.).
		
//	(3) Fluent -> 	Advanced version of explicit wait.
//					Allows you to:
//					Define polling frequency (how often to check)
//					Ignore specific exceptions
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
//		implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.cssSelector("input[id='_R_64qjbjb9pb6amH1_']")).sendKeys("deenlje@gmail.com");
//		driver.findElement(By.xpath("//input[@id='_R_66qjbjb9pb6amH1_']")).sendKeys("Iwonttellu");
		driver.findElement(By.cssSelector("input#_R_66qjbjb9pb6amH1_")).sendKeys("Iwonttellu");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		System.out.println(driver.findElement(By.cssSelector("span.x193iq5w")).getText());
		
	}

}
