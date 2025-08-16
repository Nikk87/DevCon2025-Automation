package com.devcon2025.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.sql.Driver;

import org.apache.commons.io.FileUtils;


public class RegistrationTests extends BaseTest {
	    @Test(priority=1)
        public void testPageLoad() {
        	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        	
        	Assert.assertTrue(driver.getTitle().contains("Practice Page"));
        }
	    @Test(priority=2)
	    public void testFormFilling() {
	    	driver.findElement(By.id("name")).sendKeys("Nikhil");
	    	
	    	driver.findElement(By.xpath("//input[@value=''radio2]")).isSelected();
	    	
	    	driver.findElement(By.id("checkBoxOption1")).click();
	    	driver.findElement(By.id("checkBoxOption2")).click();
	    	
	    	Assert.assertTrue(driver.findElement(By.id("checkBoxOption2")).isSelected());
	    }
	    @Test(priority=3)
	    public void testDropdownAndCalendar() {
	    	Select dropdown= new Select(driver.findElement(By.id("dropdown-class-example")));
	    	
	    	dropdown.selectByVisibleText("Option2");
	    }
	    @Test(priority=4)
	    public void testWindowAndIframe() {
	    	String mainWindow=driver.getWindowHandle();
	    	driver.findElement(By.id("openwindow")).click();
	    	
	    	for(String win: driver.getWindowHandles()) {
	    		if(!win.equals(mainWindow)) {
	    			driver.switchTo().window(win);
	    			Assert.assertTrue(driver.getTitle().length()>0);
	    			driver.close();
	    		}
	    	}
	    	driver.switchTo().frame("courses-iframe");
	    	driver.switchTo().defaultContent();
	    }
	    
	    
}
