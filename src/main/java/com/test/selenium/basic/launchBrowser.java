package com.test.selenium.basic;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class launchBrowser {

	public static void main(String[] args) throws Exception {
		System.out.println("Sikandar");

      ChromeOptions options = new ChromeOptions();
      options.addArguments("--disable-notifications");
      //options.addArguments("headless");

		WebDriver driver= new ChromeDriver(options);//
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
		
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		

	}

}
