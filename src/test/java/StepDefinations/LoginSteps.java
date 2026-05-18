package StepDefinations;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	WebDriver driver = null;
	
	@Given("user enables feature flag")
	public void setUpFeatureflags(DataTable table) {
		
		/*List<String> flags = table.asList();
		
		for (String s : flags) {
			System.out.println("Flag name is :"+s);
		}*/
		
		List <List<String>> flags = table.asLists();
		for(List<String> row: flags) {
			for(String cell : row) {
				System.out.println(cell+"\t");
			}
			System.out.println();
		}
	}
	
	@Given("User is on login page")
	public void user_is_on_login_page() {
	     driver = new ChromeDriver();
	     
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	     driver.get("https://www.saucedemo.com/v1/");
	}

	@When("User enters username {string} and password {string}")
	public void user_enters_username_and_password(String username, String password) {
	    driver.findElement(By.id("user-name")).sendKeys(username);
	    driver.findElement(By.id("password")).sendKeys(password);
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
	    driver.findElement(By.id("login-button")).click();
	}

	@Then("User should on home screen")
	public void user_should_on_home_screen() {
	     String current_url = driver.getCurrentUrl();
	     String expected_url = "https://www.saucedemo.com/v1/inventory.html";
	    
	     Assert.assertEquals(expected_url,current_url);
	}


}
