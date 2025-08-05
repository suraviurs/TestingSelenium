package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Tutorialspointtextbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		        System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\suravi.kurs\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");

		        // Initialize WebDriver
		        WebDriver driver = new ChromeDriver();

		        // Open the TutorialsPoint page
		        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");

		        // Maximize window
		        driver.manage().window().maximize();

		        // Create WebDriverWait
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Fill in the text boxes using explicit waits
		        driver.findElement(By.xpath("//*[@id=\"fullname\"]")).sendKeys("Suravi");

		        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("suravurs1@gmail.com");

		        driver.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("#456, Chennai, India");

		        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("abc123");

		        // Click the submit button
		        driver.findElement(By.xpath("//*[@id=\"TextForm\"]/div[5]/input")).click();
		      

               WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output")));
               System.out.println("Output:\n" + output.getText());

		        

		        // Close the browser
		        driver.quit();
		    
		

		    }
		
	}


