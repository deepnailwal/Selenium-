package eclipse1.demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator_test {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
//Medium level		
		
//1)    Locate username field using:
//		-ID
//		-CSS Selector
//		-XPath
//
//		driver.get("https://www.saucedemo.com/");
//		driver.findElement(By.cssSelector("#user-name"));
////		System.out.println("exec1")
//		driver.findElement(By.id("user-name"));
//		driver.findElement(By.className("input_error")).sendKeys("hello");
//		driver.quit();
		
//  2)Locate password field using:
//    -CSS Selector (attribute-based)
//    -XPath (contains method)
//		
//		driver.findElement(By.cssSelector("input[id='password']")).sendKeys("hiii");
//		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("hii");
//		driver.findElement(By.xpath("//input[contains(@id,'pass')]")).sendKeys("hiii");
		
		
//	3)Locate login button using:
//		-Class name
//		-CSS Selector (tag + class)
//		-XPath (text-based if possible)	
			
//		driver.findElement(By.className("submit-button"));
//		driver.findElement(By.cssSelector("input.submit-button")).click();
//		driver.findElement(By.xpath("//input[@value='Login']")).click();
//		
//		
		
		
//2) Medium - Advanced
		
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		driver.findElement(By.xpath("//input[@id='checkbox]")).getText();
		System.out.println(driver.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("type"));
		}

}
