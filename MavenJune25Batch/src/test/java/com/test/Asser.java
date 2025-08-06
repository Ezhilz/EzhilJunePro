package com.test;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Asser {	
	@Test
	public void tc1() {
	System.out.println("test case 1");
	System.out.println("test case 2");
	System.out.println("test case 3");

	}
	
	@Test
	public void tc2() {
		System.out.println("test case 4");
		Assert.assertTrue(false);
		System.out.println("test case 5");

	}
	
	@Test
	public void tc3() {
		System.out.println("test case 6");
		System.out.println("test case 7");

	}
}
