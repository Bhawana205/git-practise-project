package com.baseutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	WebDriver driver;
	
	public void launchBrowser() {
		
		driver = new FirefoxDriver();
	}
	
	
	
}
