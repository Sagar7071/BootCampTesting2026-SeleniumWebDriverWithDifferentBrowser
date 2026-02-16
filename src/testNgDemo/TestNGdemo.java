package testNgDemo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestNGdemo {
	
	@Test //belongs to testNG
	public void ChromeTest() {
		
		System.out.println("ChromeTest method...");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		driver.quit();
		
	}
    
	@Test //belongs to testNG
	public void FirefoxTest() {
		
		System.out.println("FirefoxTest method...");
        FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		driver.quit();
		
	}
    
	@Test //belongs to testNG
	public void EdgeTest() {
		
		System.out.println("EdgeTest method...");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		driver.quit();
		
	}

}