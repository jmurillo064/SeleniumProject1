package guru99Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Guru99Project {
	
	ChromeDriver driver;
	String url = "https://demo.guru99.com/V1/index.php";
	
	public void invokeBrowser() {
		
	    System.setProperty("webdriver.chrome.driver", "/Users/redcodedev2/eclipse/jee-2026-032/chromedriver");
	    driver = new ChromeDriver();
	    
	    driver.manage().window().maximize();
	    driver.manage().deleteAllCookies();
	    driver.get(url);
	    
	}
	
	public void login(String username, String password) {
		
		WebElement usernameElement = driver.findElement(By.name("uid"));
		usernameElement.sendKeys(username);
		
		WebElement passwordElement = driver.findElement(By.name("password"));
		passwordElement.sendKeys(password);
		
		driver.findElement(By.name("btnLogin")).click();
		
	}
	
	public void addNewCustumer() {
		
		driver.findElement(By.linkText("New Customer")).click();
		
		driver.findElement(By.name("name")).sendKeys("Daniela");
		
		//driver.findElement(By.xpath("//input[@value=1][2]")).click(); // Relative xpath
		// Obtener todos los radio buttons del grupo
		List<WebElement> radioButtons = driver.findElements(By.name("rad1"));
		radioButtons.get(0).click(); // male (índice 0)
		radioButtons.get(1).click(); // female (índice 1)
		
		driver.findElement(By.name("dob")).sendKeys("04/06/2026");
		
		driver.findElement(By.name("addr")).sendKeys("La loma");
		
		driver.findElement(By.name("city")).sendKeys("Calceta");
		
		driver.findElement(By.name("state")).sendKeys("Manabi");
		
		driver.findElement(By.name("pinno")).sendKeys("123456");
		
		driver.findElement(By.name("telephoneno")).sendKeys("0987654321");
		
		String emailid = "test" + System.currentTimeMillis() + "@fake.com";
		System.out.println("Email: " + emailid);
		driver.findElement(By.name("emailid")).sendKeys(emailid);	
		
		driver.findElement(By.name("sub")).click();
		
	}

	public static void main(String[] args) {
		
		Guru99Project gu = new Guru99Project();
		
		gu.invokeBrowser();
		
		gu.login("mngr662510", "YrAtYga");
		
		gu.addNewCustumer();

	}

}
