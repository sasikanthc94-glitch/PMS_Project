package MgmAdmin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Ad_Tenant {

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
       // Step 4: Verify Dashboard is displayed
        WebElement dashboard = driver.findElement(By.id("dashboard")); 
        //Step 5: Navigate to Tenants module
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Tenants')]"))).click();
     // Step 6: Go to Tenants
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[//*[@id=\"root\"]/div[3]/div[2]/div[1]/div/div[2]/a[3]/div[1],'Tenants')]"))).click();
        boolean propertyListed = driver.findElements(By.xpath("//div[contains(text(//*[@id=\"root\"]/div[3]/div[2]/div[2]/div/div),'Bala')]")).size() > 0;
        Assert.assertTrue(propertyListed, " Tenant should be displayed in Tenants module!");


	}

}
