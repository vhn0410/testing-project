package New;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Test {
	
	WebDriver driver;
	JavascriptExecutor jse;
	public void invokeBrowser() {
		
		try {
			System.setProperty("webdriver.chrome.driver", "C:\\My_Data\\Daihoc\\Kiem-thu\\pracs\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"); 
			driver = new ChromeDriver();
			
			driver.manage().deleteAllCookies();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
			
			
			driver.get("https://www.facebook.com/");
			
			searchCourse();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void searchCourse() {
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("123");
		driver.findElement(By.id("pass")).sendKeys("123");
		driver.findElement(By.name("login")).click();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		jse = (JavascriptExecutor)driver;
		jse.executeScript("scroll(0, 1000)"); //execute a script


	}
//	
	public static void main(String[] args) {
		
		Test a = new Test();
		a.invokeBrowser();
		
		
		
		
	}
	
}
