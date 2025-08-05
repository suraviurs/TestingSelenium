package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TPLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\suravi.kurs\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe"); // Path to ChromeDriver
	       WebDriver driver = new ChromeDriver();
	       driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	       String title = driver.getTitle();
	       System.out.println("The page title is :"+ title);
	       String url = driver.getCurrentUrl()	;
	       System.out.println("The url is :"+url);
	       
	       driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[6]/a")).click();
	       driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[1]/a")).click();
	       driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[2]/a")).click();

	}

}
