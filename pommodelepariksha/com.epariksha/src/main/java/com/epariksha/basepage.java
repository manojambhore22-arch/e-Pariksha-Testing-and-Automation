package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeSuite;

	public class basepage {
	    protected WebDriver driver;

	    @BeforeSuite
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("http://ccst-testvm.pune.cdac.in:8080/epAdmin/index.jsp");
	    }

	    @AfterSuite
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

