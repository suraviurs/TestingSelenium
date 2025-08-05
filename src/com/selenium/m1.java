package com.selenium;
 

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class m1 {
	public static void main(String[]args)
	{
//	 ChromeOptions options = new ChromeOptions();
//     options.addArguments("--disable-cache");
//     options.addArguments("--no-sandbox");
//     options.addArguments("--disable-extensions");
     System.setProperty("webdriver.chrome.driver", "C:\\Users\\suravi.kurs\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
     WebDriver driver = new ChromeDriver();
//     driver.manage().window().maximize();
     driver.get("https://Google.com");
//     driver.findElement(By.name("q")).sendKeys("w3schools");
	}
}

 