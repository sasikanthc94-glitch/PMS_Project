package Mgmmanagerlogin;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class manager_login {


		public static void main(String[] args) {
			// TODO Auto-generated method stub
			 // Set ChromeDriver path (update path for your system)
	        System.setProperty("webdriver.chrome.driver", "C:\\\\\\\\Users\\\\\\\\sasiukanth\\\\\\\\Downloads\\\\\\\\chromedriver-win32\\\\\\\\chromedriver-win32\\\\\\\\Chromedriver.exe");
	        
	        // Initialize browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        // Step 1: Enter URL → Go to Login Page
	        driver.get("https://mgm-properties.netlify.app/");
	        
	        // Step 2: Enter Username & Password
	        driver.findElement(By.id("email")).sendKeys("mgmmanager@gmail.com");
	        driver.findElement(By.id("password")).sendKeys("Mgmmanager@2025");
	        
	        // Step 3: Click Login Button
	        driver.findElement(By.id("loginBtn")).click();
	        
}
}
