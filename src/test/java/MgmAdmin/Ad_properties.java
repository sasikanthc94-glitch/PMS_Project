package MgmAdmin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Ad_properties {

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
		          .sendKeys("mgmadmin@gmail.com");

		    // Step 3: Enter Manager Password
		    driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[1]/form/div[2]/div/input='Password']"))
		          .sendKeys("Mgmadmin@2025");  // replace with actual password

		    // Step 4: Click Sign In
		    driver.findElement(By.xpath("//button[//*[@id=\"root\"]/div[3]/div[1]/form/button,'Sign In']")).click();
		 // Step 5: Verify Dashboard is displayed
	        WebElement dashboard = driver.findElement(By.id("dashboardPage")); 
	        // Step 6: click on properties module 
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Properties')]"))).click();
	        // Step 7: Search property
	        driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/div[2]/div/input='Search by property, location or owner']")).sendKeys("Ravi Owner");

	        boolean propertyListed = driver.findElements(By.xpath("//div[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div),'Ravi Owner')]")).size() > 0;
	        Assert.assertTrue(propertyListed, "Newly added property should be displayed in Properties module!");

	}

}
