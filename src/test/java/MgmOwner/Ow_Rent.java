package MgmOwner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Ow_Rent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		     // Step 4: Verify Dashboard is displayed
		        WebElement dashboard = driver.findElement(By.id("dashboard")); 
		        // change locator if needed
		     // Step 5: Click Add Tenant
			    driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/button,'+ Add Tenant')]")).click();

			    // Step 6: Fill Tenant Form
			    driver.findElement(By.xpath("//input[//*[@id=\"fullName\"]='Enter full name']")).sendKeys("Hari");
			    driver.findElement(By.xpath("//input[//*[@id=\"emailAddress\"]='Enter email address']")).sendKeys("Hari@gmail.com");
			    driver.findElement(By.xpath("//input[//*[@id=\"phoneNumber\"]='Enter phone number']")).sendKeys("9876543210");
			    driver.findElement(By.xpath("//input[//*[@id=\"address\"]='Enter address']")).sendKeys("Bengaluru, India");

			    driver.findElement(By.xpath("//input[//*[@id=\"securityDeposit\"]='Enter security deposit']")).sendKeys("850000");
			    driver.findElement(By.xpath("//input[//*[@id=\"maintanance\"]='Enter maintanance charge']")).sendKeys("4000");

			    driver.findElement(By.xpath("//input[//*[@id=\"leaseStartDate\"]='mm/dd/yyyy'][1]")).sendKeys("09/05/2025");
			    driver.findElement(By.xpath("//input[//*[@id=\"leaseEndDate\"]='mm/dd/yyyy'][2]")).sendKeys("09/05/2026");

			    driver.findElement(By.xpath("//input[//*[@id=\"contactName\"]='Enter contact name']")).sendKeys("Nalles");
			    driver.findElement(By.xpath("//input[//*[@id=\"contactPhone\"]='Enter contact phone']")).sendKeys("9123456789");

			    driver.findElement(By.xpath("//input[//*[@id=\"bankName\"]='Enter Bank name']")).sendKeys("SBI");
			    driver.findElement(By.xpath("//input[//*[@id=\"accountNumber\"]='Enter Account Number']")).sendKeys("123456789");
			    driver.findElement(By.xpath("//input[//*[@id=\"branch\"]='Enter Bank branch']")).sendKeys("HSR Layout");
			    driver.findElement(By.xpath("//input[//*[@id=\"ifscNumber\"]='Enter IFSC code']")).sendKeys("SBIN000123");

			    // Step 7: Save
			    driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[3]/div/div/div[7],'Add Tenant')]")).click();
			    //Step 8: Navigate to Rent
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Rent')]"))).click();
		     // Step 9: Search Tenant name
		        driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/div[2]/div/input='Search by Tenant name ']")).sendKeys("Test Tenant");

		       
		        boolean propertyListed = driver.findElements(By.xpath("//div[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div),'Test Tenant')]")).size() > 0;
		        Assert.assertTrue(propertyListed, "Newly added tenant should be displayed in Rent module!");


	}

}
