package MgmAdmin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Ad_Rent {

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
        driver.findElement(By.id("email")).sendKeys("mgmadmin@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Mgmadmin@2025");
        
        // Step 3: Click Login Button
        driver.findElement(By.id("loginBtn")).click();
     // Step 4: Verify Dashboard is displayed
        WebElement dashboard = driver.findElement(By.id("dashboard")); 
      //Step 5: Click Rent
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Rent')]"))).click();
     // Step 6: Search Tenant name
        driver.findElement(By.xpath("//input[//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div/div[1]/div[2]/div/input='Search by Tenant name ']")).sendKeys("Sheik");
       // step 7: verify tenant detail displayed  
        boolean TenantListed = driver.findElements(By.xpath("//div[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div),'Sheik')]")).size() > 0;
        Assert.assertTrue(TenantListed, "Tenant should be displayed in Rent module!");


	}

}
