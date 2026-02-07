package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class userpage {
	    WebDriver driver;

	    @FindBy(id="Image6")
	    WebElement userMenu;

	    @FindBy(id="anchornewuser")
	    WebElement newUserButton;

	    @FindBy(id="idTxtFName")
	    WebElement firstNameField;

	    @FindBy(id="idTxtMName")
	    WebElement middleNameField;

	    @FindBy(id="idTxtLname")
	    WebElement lastNameField;

	    @FindBy(id="idTxtDOB")
	    WebElement dobField;

	    @FindBy(className="monthBackwardButton")
	    WebElement backwardMonthButton;

	    @FindBy(className="dayNormal")
	    WebElement daySelect;

	    @FindBy(id="idTxtEmail")
	    WebElement emailField;

	    @FindBy(id="idTxtContactNo")
	    WebElement contactNumberField;

	    @FindBy(id="idGenderM")
	    WebElement genderMaleRadio;

	    @FindBy(xpath="//input[@value='Save']")
	    WebElement saveButton;

	    public userpage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void createUser(String fname, String mname, String lname, String email, String contact) {
	        userMenu.click();
	        newUserButton.click();
	        firstNameField.sendKeys(fname);
	        middleNameField.sendKeys(mname);
	        lastNameField.sendKeys(lname);

	        dobField.click();
	        backwardMonthButton.click();
	        daySelect.click();

	        emailField.sendKeys(email);
	        contactNumberField.sendKeys(contact);
	        genderMaleRadio.click();
	        saveButton.click();
	    }
	}

