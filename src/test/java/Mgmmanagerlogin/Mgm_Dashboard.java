package Mgmmanagerlogin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Mgm_Dashboard {
	@Test
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Set ChromeDriver path (update path for your system)
        System.setProperty("webdriver.chrome.driver", "C:\\\\\\\\Users\\\\\\\\sasiukanth\\\\\\\\Downloads\\\\\\\\chromedriver-win32\\\\\\\\chromedriver-win32\\\\\\\\Chromedriver.exe");
        
        // Initialize browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		    // Step 1: Open URL
		    driver.get("https://mgm-properties.netlify.app/");

		    // Step 2: Enter Manager Email
		    driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[1]/form/div[1]/input='Email Address']"))
		          .sendKeys("mgmmanager@gmail.com");

		    // Step 3: Enter Manager Password
		    driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[1]/form/div[2]/div/input='Password']"))
		          .sendKeys("Manager@2025");  // replace with actual password

		    // Step 4: Click Sign In
		    driver.findElement(By.xpath("//button[//*[@id=\"root\"]/div[3]/div[1]/form/button,'Sign In']")).click();
		 // Step 5: Verify Dashboard is displayed
	        WebElement dashboard = driver.findElement(By.id("dashboardPage")); 
	        
	        if (dashboard.isDisplayed()) {
	            System.out.println("✅ Test Passed: Dashboard page displayed.");
	        } else {
	            System.out.println("❌ Test Failed: Dashboard not displayed.");
	        }

		    

		    
		}


	}

