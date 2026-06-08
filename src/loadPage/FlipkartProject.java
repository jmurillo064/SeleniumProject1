package loadPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import utils.WaitUtility;

public class FlipkartProject {
	
	ChromeDriver driver;
	String url = "https://www.flipkart.com/account/login?ret=%2Faccount%2Forders%3Flink%3Dhome_orders&fromMyOrdersPage=true";
	
	public void invokeBrowser() {
		
	    System.setProperty("webdriver.chrome.driver", "/Users/redcodedev2/eclipse/jee-2026-032/chromedriver");
	    driver = new ChromeDriver();
	    
	    driver.manage().window().maximize();
	    driver.manage().deleteAllCookies();
	    
	    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	    
	    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    driver.get(url);
	    
	}
	
	public void mouseOver() {
		
		WaitUtility.waitTillElementVisibile(driver, By.xpath("//span[text()='Electronics']"), 10);
		
		WebElement electronicsElement = driver.findElement(By.xpath("//span[text()='Electronics']"));
		
		Actions actions = new Actions(driver);
		
		actions.moveToElement(electronicsElement).build().perform();
		
		WaitUtility.waitTillElementVisibile(driver, By.xpath("(//a[text()='Samsung'])[1]"), 10);
		
		WebElement samsungElement = driver.findElement(By.xpath("(//a[text()='Samsung'])[1]"));
		
		actions.moveToElement(samsungElement).click().build().perform();
	}
	
	public static void main(String[] args) {
		
		FlipkartProject fk = new FlipkartProject();
		
		fk.invokeBrowser();
		
		fk.mouseOver();
		
	}

}
