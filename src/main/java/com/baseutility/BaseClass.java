package com.baseutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BaseClass {

	WebDriver driver;
	
	public void launchBrowser() {
		

		driver = new ChromeDriver();

	}
	
	
}
