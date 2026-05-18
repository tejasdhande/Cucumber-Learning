package StepDefinations;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangehrmSteps {

	WebDriver driver = null;

	@Given("User is on login page of orange hrm application")
	public void user_is_on_login_page_of_orange_hrm_application() {

		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("user enters valid username {string} and password {string}")
	public void user_enters_valid_username_and_password(String username, String password) {
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);

	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}

	@Then("Home Page should be displayed")
	public void home_page_should_be_displayed() {

		String current_url = driver.getCurrentUrl();
		String expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";

		Assert.assertEquals(expected_url, current_url);
	}

	@When("User clicks on leave button")
	public void user_clicks_on_leave_button() {

		driver.findElement(By.xpath("//span[text()='Leave']")).click();

	}

	@Then("seach button should be displayed")
	public void seach_button_should_be_displayed() {
		boolean isDisplayedStatus = driver.findElement(By.xpath("//button[text()=' Search ']")).isDisplayed();
		Assert.assertTrue(isDisplayedStatus);
	}

	@When("user clicks on user image")
	public void user_clicks_on_user_image() {
		driver.findElement(By.xpath("//img[@alt='profile picture']")).click();
	}

	@Then("logout link should be displayed")
	public void logout_link_should_be_displayed() throws InterruptedException {
		Thread.sleep(5000);
		boolean isDisplayedStatus = driver.findElement(By.xpath("//a[text()='Logout']")).isDisplayed();
		Assert.assertTrue(isDisplayedStatus);
	}

}
