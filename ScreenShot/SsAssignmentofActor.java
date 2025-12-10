package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

public class SsAssignmentofActor {
	public static void main(String[] args) throws IOException {
		
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-notifications");
	
	String name="FavActor";
	
	LocalDateTime date=LocalDateTime.now();
	String time=date.toString().replace(":", "-");
	String fileName=name+time;
	
	WebDriver driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.instagram.com/aliaabhatt/?hl=en");
	
	WebElement profilePhoto = driver.findElement(By.xpath("//img[@class='xpdipgo x972fbf x10w94by x1qhh985 x14e42zd xk390pu x5yr21d xdj266r x14z9mp xat24cr x1lziwak xl1xv1r xexx8yu xyri2b x18d9i69 x1c1uobl x11njtxf xh8yej3']"));
	
	File from = profilePhoto.getScreenshotAs(OutputType.FILE);
	File to =new File("C:\\SeleniumScreenShot\\"+fileName+".png");
	FileHandler.copy(from ,to);
	

}

}

