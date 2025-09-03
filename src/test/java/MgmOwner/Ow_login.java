package MgmOwner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ow_login {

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
	        driver.findElement(By.id("email")).sendKeys("owner@gmail.com");
	        driver.findElement(By.id("password")).sendKeys("Owner@2025");
	        
	        // Step 3: Click Login Button
	        driver.findElement(By.id("loginBtn")).click();
	        // Step 4: verify Dashboard page is displayed
             WebElement dashboard = driver.findElement(By.id("dashboardPage")); 
	        
	        if (dashboard.isDisplayed()) {
	            System.out.println("✅ Test Passed: Dashboard page displayed.");
	        } else {
	            System.out.println("❌ Test Failed: Dashboard not displayed.");
	        }
	        

	}

}
