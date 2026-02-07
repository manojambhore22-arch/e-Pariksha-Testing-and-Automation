package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class loginpage {
	    WebDriver driver;

	    @FindBy(name="txtUserId")
	    WebElement usernameField;

	    @FindBy(name="txtPassword")
	    WebElement passwordField;

	    @FindBy(id="Image6")
	    WebElement loginButton;

	    public loginpage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void login(String user, String pass) {
	        usernameField.sendKeys(user);
	        passwordField.sendKeys(pass);
	        loginButton.click();
	    }
	}

