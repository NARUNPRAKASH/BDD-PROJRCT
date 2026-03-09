package stepDefinitions;

import org.openqa.selenium.By;

import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseTest {

@Given("user open browser")
public void user_open_browser() {
    setup();
}

@When("user open login page")
public void open_login_page() {
    driver.get("https://the-internet.herokuapp.com/login");
}

@And("user enter username")
public void enter_username() throws InterruptedException {
    driver.findElement(By.id("username")).sendKeys("tomsmith");
    Thread.sleep(3000);
}

@And("user enter password")
public void enter_password() throws InterruptedException {
    driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
    Thread.sleep(3000);
}

@And("user click login button")
public void click_login_button() throws InterruptedException {
    driver.findElement(By.cssSelector("button[type='submit']")).click();
    Thread.sleep(5000);
}

@Then("user should see success message")
public void verify_success_message() {
    String title = driver.getTitle();
    System.out.println("Page title is: " + title);
}

@And("close browser")
public void close_browser() {
    tearDown();
}

}