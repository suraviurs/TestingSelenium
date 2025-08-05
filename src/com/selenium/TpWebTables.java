package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TpWebTables {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\suravi.kurs\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe"); // Path to ChromeDriver
	       WebDriver driver = new ChromeDriver();
	       driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	       String title = driver.getTitle();
	       System.out.println("The page title is :"+ title);
	       String url = driver.getCurrentUrl()	;
	       System.out.println("The url is :"+url);
	       
	       driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button")).click();
	       Thread.sleep(3000);
	       driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Suravi");
	       driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("Urs");
	       driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("suraviurs1@gmail.com");
	       driver.findElement(By.xpath("//*[@id=\"age\"]")).sendKeys("2234");
	       driver.findElement(By.xpath("//*[@id=\"salary\"]")).sendKeys("1,00,000777845784786779999000990");
	       driver.findElement(By.xpath("//*[@id=\"deparment\"]")).sendKeys("Automation testing");
	       driver.findElement(By.xpath("//*[@id=\"RegisterForm\"]/div[2]/input")).click();
	       driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[2]")).click();
	       driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[1]")).click();
	       Thread.sleep(3000);
	       driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input")).sendKeys("Suravi");
	       driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[2]/input")).click();
	}

}
