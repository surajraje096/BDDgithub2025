package Stepdefination;

import java.awt.SecondaryLoop;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.util.TimeUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginStepdefination {

	static WebDriver driver;

	@Given("user lonch the browser")
	public void user_lonch_the_browser() {

		System.setProperty("webdriver.chrome.driver",
				"D:\\selenium\\Chrome\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(2000, TimeUnit.SECONDS);

		driver.get("https://www.saucedemo.com/v1/");
	}

	@Then("user enter username")
	public void user_enter_username() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("user enter password")
	public void user_enter_password() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("user click login Button")
	public void user_click_login_button() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

}
