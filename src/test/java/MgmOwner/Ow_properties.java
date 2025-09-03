package MgmOwner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Ow_properties {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		          .sendKeys("owner@gmail.com");

		    // Step 3: Enter Manager Password
		    driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[1]/form/div[2]/div/input='Password']"))
		          .sendKeys("Owner@2025");  // replace with actual password

		    // Step 4: Click Sign In
		    driver.findElement(By.xpath("//button[//*[@id=\"root\"]/div[3]/div[1]/form/button,'Sign In']")).click();
		 // Step 4: Verify Dashboard is displayed
	        WebElement dashboard = driver.findElement(By.id("dashboardPage"));
	     // Step 5: Navigate to Properties
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Properties')]"))).click();

	        // Step 6: Click Add Property
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/div[1]/div[2]/button[1]),'+ Add Property')]"))).click();

	        // Step 7: Fill Property Form
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[2]/div[2]/div[1]/input='Enter Property Name']")).sendKeys("Ramvilla");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[2]/div[2]/div[2]/button='Enter Property Type']")).sendKeys("Villa");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[2]/div[3]/div/input='Enter Square Feet']")).sendKeys("2000");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[2]/div[2]/div[1]/input='Enter Owner Name']")).sendKeys("Ravi Owner");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[3]/div[2]/div[2]/input='Enter Email Address']")).sendKeys("ravi@gmail.com");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[3]/div[3]/div[1]/input='Enter Phone Number']")).sendKeys("9876543210");
	        driver.findElement(By.xpath("//input[//*[@id=\"radix-«r1»\"]/div[2]/div[3]/div[3]/div[2]/input='Enter Owner Address']")).sendKeys("Bangalore, India");

	        // Step 6: Create Property
	        driver.findElement(By.xpath("//button[contains(text(),'Create Property')]")).click();

	        // use WebDriverWait in real test
	        driver.findElement(By.xpath("//input[@placeholder='Search by property, location or owner']"))
	              .sendKeys("Automation Owner");
	     // Step 7: click Logout module 
	        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Logout')]"))).click();
	        // Step 8: click logout Button
	        driver.findElement(By.id("logoutBtn")).click();
	     // Step 9: click logout Button
	        driver.findElement(By.id("logoutBtn")).click();
	        //Step 10: verify Login page is Displayed
	        WebElement Login = driver.findElement(By.id("Loginpage")); 
	        // Step 11: Admin Login
	        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[//*[@id=\\\"root\\\"]/div[3]/div[1]/form/div[1]/input='Email Address']"))).sendKeys("mgmadmin@gmail.com");
	        driver.findElement(By.xpath("//input[//*[@id=\\\"root\\\"]/div[3]/div[1]/form/div[2]/div/input='Password']")).sendKeys("Admin@2025");
	        driver.findElement(By.xpath("//button[contains(text(),'Sign In')]")).click();

	        // Step 12: Go to Properties
	        wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\"root\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Properties')]"))).click();

	        // Step 13: Search property
	        driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/div[2]/div/input='Search by property, location or owner']")).sendKeys("Ravi Owner");

	       
	        boolean propertyListed = driver.findElements(By.xpath("//div[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div),'Automation Owner')]")).size() > 0;
	        Assert.assertTrue(propertyListed, "Newly added property should be displayed in Properties module!");

	}

}
