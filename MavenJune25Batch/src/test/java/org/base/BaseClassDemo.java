package org.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassDemo {
	public static WebDriver driver;
	public static void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}
	
	public static void maximizeWindow() {
		driver.manage().window().maximize();
	} 
	
	public static void loadUrl(String url) {
		driver.get(url);
	}
	
	public static void types(WebElement element,String name) {
		element.sendKeys(name);
	}
	public static void btnLogin(WebElement e) {
		e.click();
	}
	
	private void mouseOver(WebElement e) {
		Actions a =new Actions(driver);
		a.moveToElement(e).perform();
	}
	
	public static void quitBrowser() {
		driver.quit();
	}
}
