package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class profilepage {
	    WebDriver driver;

	    @FindBy(id="Image10")
	    WebElement profileMenu;

	    @FindBy(id="btnEdit")
	    WebElement editButton;

	    @FindBy(name="txtMNumber")
	    WebElement contactNoField;

	    @FindBy(id="btnUpdate")
	    WebElement updateButton;

	    public profilepage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void updateProfile(String newContact) {
	        profileMenu.click();
	        editButton.click();
	        contactNoField.clear();
	        contactNoField.sendKeys(newContact);
	        updateButton.click();
	    }
	}

