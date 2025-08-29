package org.doximo;

import java.util.Date;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class SampleDemo {
public static WebDriver driver;
	@BeforeClass
	public static void launch() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
			Thread.sleep(2000);
	Thread.sleep(2000);
	}
	
	@Test
	public void tc1() {		
	String title = driver.getTitle();
	//System.out.println(title);
	boolean b = title.contains("amazon");
	
	Assert.assertTrue("Verify title", b);
	}
	
	
}
