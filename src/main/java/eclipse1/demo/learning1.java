package eclipse1.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class learning1 {


	public static void main(String[] args) {
//		Invoking browser
//		Chrome-> ChromeDriver ext -> methods -> close get
//		FireFox-> FireFoxDriver ext -> methods -> close get
//		safari-> SafariDriver -> methods close get
//		WebDriver close get
//		WebDriver methods + class methods
		
//		WebDriver driver= new ChromeDriver();
//		driver.resetInputState();
//		driver.get("https://facebook.com");
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());
//		driver.quit();
		
//		2) for firefox driver 
		
		WebDriver driver1=new FirefoxDriver();
		driver1.get("https://facebook.com");
		System.out.println(driver1.getTitle());
		System.out.println(driver1.getCurrentUrl());
		driver1.quit();
		
		
	}

}
