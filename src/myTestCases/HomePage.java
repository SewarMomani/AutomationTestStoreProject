package myTestCases;

import static org.testng.Assert.assertEquals;

import java.net.Authenticator;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class HomePage extends TestData {

	@BeforeTest
	public void MySetup() {
		SetupMyTest();

	}

	@Test(priority = 1)
	public void Signup() throws InterruptedException {
		WebElement LoginAndSignup = driver.findElement(By.linkText("Login or register"));
		LoginAndSignup.click();
		// To press Continue Button
		WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));
		ContinueButton.click();
		// Inside Signup

		// Elements

		WebElement FirstNameButton = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastNameButton = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement EmailInput = driver.findElement(By.id("AccountFrm_email"));
		WebElement AddressInput = driver.findElement(By.id("AccountFrm_address_1"));
		WebElement CountryDropDown = driver.findElement(By.id("AccountFrm_country_id"));
		WebElement StateDropDown = driver.findElement(By.id("AccountFrm_zone_id"));
		WebElement CityInput = driver.findElement(By.id("AccountFrm_city"));
		WebElement PostCodeInput = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement LoginNameInput = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement PasswordInput = driver.findElement(By.id("AccountFrm_password"));
		WebElement ConfirmPassInput = driver.findElement(By.id("AccountFrm_confirm"));
		WebElement AgreeInput = driver.findElement(By.id("AccountFrm_agree"));
		WebElement Continue2Input = driver.findElement(By.cssSelector(".btn.btn-orange.pull-right.lock-on-click"));

		// Action
		FirstNameButton.sendKeys(randomFirstName);
		LastNameButton.sendKeys(randomLastName);
		EmailInput.sendKeys(TheEmail);
		AddressInput.sendKeys("Ajloun");
		Select selectCountry = new Select(CountryDropDown);
		// selectCountry.selectByVisibleText("Iraq");
		int Rand1 = rand.nextInt(CountryDropDown.findElements(By.tagName("option")).size());
		// selectCountry.selectByIndex(Rand1);
		selectCountry.selectByValue("108");
		Thread.sleep(3000);
		Select selectState = new Select(StateDropDown);
		int Rand2 = rand.nextInt(StateDropDown.findElements(By.tagName("option")).size());
		selectState.selectByIndex(Rand2);
		CityInput.sendKeys("RandomCity");
		PostCodeInput.sendKeys("RANDAMMAN");
		LoginNameInput.sendKeys(Nameforlogin);
		PasswordInput.sendKeys(PasswordAndConfirm);
		ConfirmPassInput.sendKeys(PasswordAndConfirm);
		AgreeInput.click();
		Continue2Input.click();
		// Assertion

		Assert.assertEquals(driver.getCurrentUrl().contains("success"), true);

	}

	@Test(priority = 2, enabled = true)
	public void Logout() throws InterruptedException {
		Thread.sleep(3000);
		driver.navigate().to(logoutlink);
		// Assertion

		Assert.assertEquals(driver.getCurrentUrl().contains("logout"), true);

	}

	@Test(priority = 3, enabled = true)
	public void LogIn() throws InterruptedException {
		Thread.sleep(2000);
		// Elements
		WebElement LoginAndSignup = driver.findElement(By.linkText("Login or register"));
		LoginAndSignup.click();
		// login information
		WebElement LoginInputFeild = driver.findElement(By.id("loginFrm_loginname"));
		WebElement PassowrdFeild = driver.findElement(By.id("loginFrm_password"));
		WebElement LoginButton = driver.findElement(By.xpath("//button[@title='Login']"));
		// Action

		LoginInputFeild.sendKeys(Nameforlogin);
		PassowrdFeild.sendKeys(PasswordAndConfirm);
		LoginButton.click();
		// Assertion

		Assert.assertEquals(driver.getCurrentUrl().contains("account"), true);

	}

	@Test(priority = 4, enabled = true)
	public void AddRandomItem() throws InterruptedException {
		Thread.sleep(3000);
		driver.navigate().to("https://automationteststore.com/");

		int totalitem = driver.findElements(By.className("prdocutname")).size();
		int RandItem = rand.nextInt(totalitem);
		driver.findElements(By.className("prdocutname")).get(RandItem).click();
		if (driver.getCurrentUrl().contains("product_id=116")) {

			driver.findElement(By.id("option344747")).click();

		}

		driver.findElement(By.className("productpagecart")).click();

	}

	@Test(priority = 5, enabled = true)
	public void Checkout() throws InterruptedException {
		WebElement checkoutbutton = driver.findElement(By.id("cart_checkout1"));
		checkoutbutton.click();
		WebElement CheckoutOrder = driver.findElement(By.id("checkout_btn"));
		CheckoutOrder.click();
		Thread.sleep(3000);
		String Actualvalue=driver.findElement(By.className("heading1")).getText();
		String ExpectedValue="YOUR ORDER HAS BEEN PROCESSED!";
		Assert.assertEquals(Actualvalue, ExpectedValue);
		

	}
	@Test
	public void () {
	System.out.println("sewar");
	}

}
