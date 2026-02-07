package com.epariksha;


	

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class modulepage {
	    WebDriver driver;

	    @FindBy(xpath="//img[@id=\"Image7\"]")
	    WebElement courseForModuleMenu;
	    
	    @FindBy(xpath="//div[@id=\"187\"]")
	    WebElement selectcourseForModuleMenu;

	    @FindBy(xpath="//div[@onclick=\"javascript:showModalDiv('modalCreateModulePage');\"]")
	    WebElement addModuleButton;

	    @FindBy(xpath ="//input[@id=\"txtModuleName\"]")
	    WebElement moduleNameField;

	    @FindBy(xpath ="//a[@onclick=\"javascript:AddModule()\"]")
	    WebElement moduleSaveButton;
	    @FindBy(xpath ="//a[@href=\"javascript:closeAddModules();\"]")
	    WebElement cancelmoduleSaveButton;

	    public modulepage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void createModule(String moduleName) {
	        courseForModuleMenu.click();
	        selectcourseForModuleMenu.click();
	        addModuleButton.click();
	        moduleNameField.sendKeys(moduleName);
	        moduleSaveButton.click();
	        cancelmoduleSaveButton.click();
	    }
	}

