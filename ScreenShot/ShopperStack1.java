package ScreenShot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperStack1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.id("kids")).click();
		driver.findElement(By.xpath("//a[contains(text(),'T-Shirts')]")).click();

//		try {
//			WebElement medicine = driver.findElement(By.xpath("//img[contains(@alt,'All-in-one Digestive')]"));
//			
//		}
		
		
	}

}
