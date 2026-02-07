package com.epariksha;


	

	import org.testng.Assert;
import org.testng.annotations.Test;

	public class practicetest  extends basepage {

	    @Test(priority=1)
	    public void loginTest() {
	        loginpage loginPage = new loginpage(driver);
	        loginPage.login("1002", "eParikshaAdmin#123");
	        Assert.assertTrue(driver.getTitle().contains("Admin Home"), "Login failed!");
	    }

	    @Test(priority=2)
	    public void createUserTest() {
	        userpage userPage = new userpage(driver);
	        userPage.createUser("Manoj", "Baliram", "Ambhore", "manoj@test.com", "1234567890");
	    }

	    @Test(priority=3)
	    public void createCourseTest() {
	        coursepage coursePage = new coursepage(driver);
	        coursePage.createCourse("Automation Course2", "AUTO2");
	    }

	    @Test(priority=4)
	    public void createModuleTest() {
	        modulepage modulePage = new modulepage(driver);
	        modulePage.createModule("docker");
	    }

	    @Test(priority=5)
	    public void updateProfileTest() {
	        profilepage profilePage = new profilepage(driver);
	        profilePage.updateProfile("9876543210");
	    }

	    @Test(priority=6)
	    public void logoutTest() {
	        logoutpage logoutPage = new logoutpage(driver);
	        logoutPage.logout();
	    }
	}

