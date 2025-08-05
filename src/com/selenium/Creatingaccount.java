package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Creatingaccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
	       System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\suravi.kurs\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe"); // Path to ChromeDriver
	       WebDriver driver = new ChromeDriver();
	       driver.get("https://www.gmail.com");
	       String title = driver.getTitle();
	       System.out.println("The page title is :"+ title);
	       String url = driver.getCurrentUrl()	;
	       System.out.println("The url is :"+url);

	       driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button/span")).click();
	       driver.findElement(By.xpath(" //*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[2]/div/ul/li[1]/span[3]")).click();
	       driver.findElement(By.xpath("//*[@id=\"firstName\"]")).sendKeys("Suravi");
	       driver.findElement(By.xpath("//*[@id=\"lastName\"]")).sendKeys("Urs");
	       driver.findElement(By.xpath("//*[@id=\"collectNameNext\"]/div/button/span")).click();
	       try { Thread.sleep(3000); } catch (Exception e) {}  
//	       driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[1]/div")).click();
//	       driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[2]/ul/li[3]")).click();
	       

	}

}
