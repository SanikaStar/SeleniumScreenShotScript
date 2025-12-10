package ScreenShot;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ShopperStack {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.id("men")).click();
		
		try {
			driver.findElement(By.xpath("//div[contains(@class,'MuiPaper-root')]"));
			System.out.println("pass");
		}catch(Exception e)
		{
			String name="ShopperStack";
			LocalDateTime date=LocalDateTime.now();
			String time=date.toString().replace(":", "-");
			String filename=name+time;
			
			TakesScreenshot ts=(TakesScreenshot)driver;
			Thread.sleep(1000);
			
			File to=ts.getScreenshotAs(OutputType.FILE);
			File from=new File("C:\\SeleniumScreenShot\\"+filename+".png");
			FileHandler.copy(to, from);
			
			driver.close();
			throw new Exception("product is not display and test case fail");
		}
		driver.close();
	}

}
