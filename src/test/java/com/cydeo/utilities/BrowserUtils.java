package com.cydeo.utilities;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BrowserUtils {

    WebDriver driver;


    public static void sleep(int seconds) {
        seconds *= 1000;
        try {
            Thread.sleep(seconds);
        } catch (InterruptedException e) {

        }
    }


    public static void switchWindowAndVerify( String expectedInUrl, String expectedTitle) {
        //Return and store all window handles in a SET
        Set<String> allWindowHandles =Driver.getDriver().getWindowHandles();

        for (String each : allWindowHandles) {

            Driver.getDriver().switchTo().window(each);

            System.out.println("Current URL : " + Driver.getDriver().getCurrentUrl());
            if (Driver.getDriver().getCurrentUrl().contains(expectedInUrl)) {
                break;
            }

        }
        //Assert title contains
        String actualTitle = Driver.getDriver().getTitle();

        Assert.assertTrue(actualTitle.contains(expectedTitle));
    }


    public static void verifyTitle( String expectedTitle) {
        Assert.assertEquals(Driver.getDriver().getTitle(), expectedTitle);
    }

    public static void verifyTitleContains(WebDriver driver, String expectedTitle) {
        Assert.assertTrue(driver.getTitle().contains(expectedTitle));

    }

    /*
    This method accepts a dropdown element and returns aList<String> that contains all options values as String.
    *@param dropdownElement
    *@return actualMonth_as_String
     */

    public static List<String>  dropDownsOptions_as_String(WebElement dropdownElement){

        Select month = new Select(dropdownElement);
        //Storing all the actual options into a list of WebElements
        List<WebElement> actualMonth_WebElement = month.getOptions();

        //Creating an Empty list of String to store ACTUAL <option> as String
        List<String> actualMonthsString= new ArrayList<>();

        //looping through the List<WebElement>,getting all options texts and storing theminto List<String>
        for (WebElement each:actualMonth_WebElement){

            actualMonthsString.add(each.getText());
        }

        return actualMonthsString;
    }
}
