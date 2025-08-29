package org.testnew;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ProperDemo {
public static WebDriver driver;
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\MavenJuly25Batch\\DataDemo.properties");
		
		Properties t=new Properties(); 
		t.load(fis);
		
		String name = t.getProperty("browser");
		System.out.println(name);
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(t.getProperty("url"));

	}

}
