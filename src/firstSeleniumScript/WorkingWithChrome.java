package firstSeleniumScript;

import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithChrome {
	
	ChromeDriver driver;
	String url = "http://qatechhub.com";
	
	
	public void invokeBrowser() {
	    System.setProperty("webdriver.chrome.driver", "/Users/redcodedev2/eclipse/jee-2026-032/chromedriver");
	    driver = new ChromeDriver();
	}
	
	public void openBrowser() {
		driver.manage().window().maximize();
	}
	
	public void navigateUrl() {
		driver.get(url);
	}
	
	public void chackNameApp() {
		String name = driver.getTitle();
		if ("QA Automation Tools Trainings and Tutorials | QA Tech Hub".equalsIgnoreCase(name)) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}
	}
	
	public void navigateToFacebook() {
		driver.navigate().to("https://www.facebook.com");
	}
	
	public void backToPage() {
		driver.navigate().back();
	}
	
	public void printfUrlPage() {
		String urlPage = driver.getCurrentUrl();
		System.out.println("Print the URL of the current page: " + urlPage);
	}
	
	public void navigateForward() {
		driver.navigate().forward();
	}
	
	public void reloadPage() {
		driver.navigate().refresh();
	}
	
	public void closeBrowser() {
		//driver.close(); // to close current active window
		driver.quit(); // to close all the windows
	}
	
	public static void main(String[] args) {
		
		WorkingWithChrome wc = new WorkingWithChrome();
		
		wc.invokeBrowser();
		
		wc.openBrowser();
		
		wc.navigateUrl();
		
		wc.chackNameApp();
		
		wc.navigateToFacebook();
		
		wc.backToPage();
		
		wc.printfUrlPage();
		
		wc.navigateForward();
		
		wc.reloadPage();
		
		wc.closeBrowser();
		
	}
	

}
