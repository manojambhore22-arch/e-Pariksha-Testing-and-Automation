package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class logoutpage {
	    WebDriver driver;

	    @FindBy(xpath="//img[@src=\"images/logout.png\"]")
	    WebElement logoutButton;

	    public logoutpage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void logout() {
	        logoutButton.click();
	    }
	}

