package org.doximo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Employee {

	public static void main(String[] args) {
		//Browser configuration
				//System.setProperty("webdriver.chrome.driver", "F:\\Download\\DoximoJuly25Selenium\\chromedriver-win64\\chromedriver.exe");		
		WebDriverManager.chromedriver().setup();
				//Launch the browser-chrome
				WebDriver driver=new ChromeDriver();			
				//To maximize the window
				driver.manage().window().maximize();			
				//To open the url
				driver.get("https://www.snapdeal.com/");

	}

}
