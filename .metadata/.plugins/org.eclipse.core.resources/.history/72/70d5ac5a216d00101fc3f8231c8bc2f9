package Demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class TestFacebookRegistration {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.gecko.driver", "C:\\My_Data\\Daihoc\\Kiem-thu\\pracs\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();

		driver.get("https://vi-vn.facebook.com/");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
		
		//		
		
		driver.findElement(By.linkText("Tạo tài khoản mới")).click();
		
		driver.findElement(By.name("lastname")).sendKeys("Cao");
		driver.findElement(By.name("firstname")).sendKeys("Quynh");
		
		List <WebElement> gender = driver.findElements(By.name("sex"));
		gender.get(0).click();
		
		// select day
		Select sel1 = new Select(driver.findElement(By.id("day")));
		sel1.selectByIndex(14);
		
		// select month
		Select sel2 = new Select(driver.findElement(By.id("month")));
		sel2.selectByIndex(1);
		
		// select year
		Select sel3 = new Select(driver.findElement(By.id("year")));
		sel3.selectByValue("2004");
				
		driver.findElement(By.name("websubmit")).click();
		
		//click on a link to go to next page
		driver.findElement(By.linkText("Tìm hiểu thêm")).click();
		
		//Close all tabs except first one and switch to first tab:
		ArrayList<String> switchTabs= new ArrayList<String> (driver.getWindowHandles());
		driver.switchTo().window(switchTabs.get(1));
		driver.close();
		driver.switchTo().window(switchTabs.get(0));
		
		
		
	}
	
	
	
}
