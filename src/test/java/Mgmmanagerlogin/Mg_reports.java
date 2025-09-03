package Mgmmanagerlogin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Mg_reports {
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
        //Step 4: Dashboard page is Displayed
        WebElement dashboard = driver.findElement(By.id("dashboardPage")); 
        // Step 5:click on Reports module 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(//*[@id=\\\"root\\\"]/div[3]/div[2]/div[1]/div/div[2]/a[2]/div[1],'Reports')]"))).click();
        // Step 6: Verify Report page is Displayed
        WebElement Report = driver.findElement(By.id("Reportpage")); 
        if (dashboard.isDisplayed()) {
            System.out.println("✅ Test Passed: Dashboard page displayed.");
        } else {
            System.out.println("❌ Test Failed: Dashboard not displayed.");
        }
        
	}

}
