package com.Coforge.BrowsersDemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        ChromeDriver driver = new ChromeDriver();  
        driver.get("https://developer.chrome.com/docs/chromedriver/");
        driver.manage().window().maximize();
        driver.quit();      
	}

}
