package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Kanaka\\selenium-workspace\\Cucumber-Automation\\src\\test\\java\\Features\\Facebook.feature", 
glue = "StepDefinations",
tags = "@smoke or @password",
plugin = {
		"pretty", "html:target/cucumber.html" })
public class FacebookRunnerTest {

}
