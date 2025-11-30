package com.cydeo.step_defs;

import com.cydeo.utilities.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @After
    public void tearDownMethod(Scenario scenario){
        System.out.println("--->@After: RUNNING AFTER EACH SCENARIO");

        if (scenario.isFailed()) {

            //scenario is an object coming from Cucumber library that keeps track of the scenarios currently executed
            //will store the screenshots in an array of bytes
            byte[] screenshot = ((TakesScreenshot) Driver.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "img/png", scenario.getName());

        }

        Driver.closeDriver();

    }

}
