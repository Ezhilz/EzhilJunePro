package org.doximo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Employee {

	public static void main(String[] args) {
		//Browser Configuration		
				//System.setProperty("webdriver.chrome.driver", "F:\\May25Batch\\chromedriver-win64\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();		
				
				//Launch the browser-chrome
				WebDriver driver=new ChromeDriver(); //ctrl+shift+O		
			//To maximize the window
				driver.manage().window().maximize();
				
				//To open the url of the application
				driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}

}
