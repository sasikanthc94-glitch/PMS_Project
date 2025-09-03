package MgmOwner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ow_Logout {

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
		       // step 4: Verify Dashboard page Displayed
		       WebElement dashboard = driver.findElement(By.id("dashboardPage")); 
		       // Step 5: click Logout module 
		       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		       wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Logout')]"))).click();
		       // Step 6: click logout Button
		       driver.findElement(By.id("logoutBtn")).click();
		    // Step 7: click logout Button
		       driver.findElement(By.id("logoutBtn")).click();
		       //Step 8: verify Login page is Displayed
		       WebElement Login = driver.findElement(By.id("Loginpage")); 
		       if (Login.isDisplayed()) {
		           System.out.println("✅ Test Passed: Dashboard page displayed.");
		       } else {
		           System.out.println("❌ Test Failed: Dashboard not displayed.");

	}

	}
}
