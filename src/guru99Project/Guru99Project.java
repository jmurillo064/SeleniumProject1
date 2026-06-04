package guru99Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Guru99Project {
	
	ChromeDriver driver;
	String url = "https://demo.guru99.com/test/login.html";
	
	public void invokeBrowser() {
		
	    System.setProperty("webdriver.chrome.driver", "/Users/redcodedev2/eclipse/jee-2026-032/chromedriver");
	    driver = new ChromeDriver();
	    
	    driver.manage().window().maximize();
	    driver.manage().deleteAllCookies();
	    driver.get(url);
	    
	}
	
	public void login(String username, String password) {
		
		WebElement usernameElement = driver.findElement(By.name("email"));
		usernameElement.sendKeys(username);
		
		WebElement passwordElement = driver.findElement(By.name("passwd"));
		passwordElement.sendKeys(password);
		
		driver.findElement(By.id("SubmitLogin")).click();
		
	}

	public static void main(String[] args) {
		
		Guru99Project gu = new Guru99Project();
		
		gu.invokeBrowser();
		
		gu.login("mngr662510", "YrAtYga");
		
		

	}

}
