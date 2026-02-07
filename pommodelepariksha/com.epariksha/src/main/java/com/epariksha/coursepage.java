package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class coursepage {
	    WebDriver driver;

	    @FindBy(xpath ="//img[@id=\"Image7\"]")
	    WebElement courseMenu;

	    @FindBy(xpath="//div[@onclick=\"showAddCourse()\"]")
	    WebElement addCourseButton;

	    @FindBy(id="txtCourseName")
	    WebElement courseNameField;

	    @FindBy(id="txtCourseShortName")
	    WebElement courseAbbreviationField;

	    @FindBy(id="txtCourseDate")
	    WebElement courseDateField;

//	    @FindBy(className="monthForwardButton")
//	    WebElement nextMonthButton;

	    @FindBy(xpath="//div[@class='dayNormal'][normalize-space()='27']")
	    WebElement dateSelect;

	    @FindBy(xpath="//a[@style=\"cursor:pointer;color:#38aefe;text-decoration:none;font-size:14px\"]")
	    WebElement selectAddButton;
	    
	    @FindBy(xpath="//a[@href=\"javascript:closeAddCourses();\"]")
	    WebElement AddButtoncancel;

	    public coursepage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void createCourse(String name, String shortName) {
	        courseMenu.click();
	        addCourseButton.click();
	        courseNameField.sendKeys(name);
	        courseAbbreviationField.sendKeys(shortName);
	        courseDateField.click();
//	        nextMonthButton.click();
	        dateSelect.click();
	        selectAddButton.click();
	        AddButtoncancel.click();
	    }
	}

