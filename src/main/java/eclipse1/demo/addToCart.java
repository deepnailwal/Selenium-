package eclipse1.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class addToCart {
	
	public static void main(String[] args) {
		WebDriver dr=new ChromeDriver();
		dr.get("https://rahulshettyacademy.com/seleniumPractise/");
		List<WebElement> lsOfProducts=  dr.findElements(By.xpath("//h4[@class='product-name']"));
		System.out.println(lsOfProducts);
		
		String[] arr1= {"Cucumber","Brocolli"};
 		int number=0;
		for(int i=0;i<lsOfProducts.size();i++) {
			number +=1;
			String vgName=lsOfProducts.get(i).getText();
			vgName=vgName.split(" ")[0];
			List<String>  ar1=Arrays.asList(arr1);
			
			if(ar1.contains(vgName)) {
				dr.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click(); 
			}
		
			if(i == ar1.size()) break;
		}
		System.out.println("Number of time   " +number+  "   we check the vegetable");
	}

}
