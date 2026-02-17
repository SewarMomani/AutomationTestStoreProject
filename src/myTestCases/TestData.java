package myTestCases;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestData {
	
	
	
	String Website = "https://automationteststore.com/";
	WebDriver driver = new EdgeDriver();
	Random rand = new Random();
	String PasswordAndConfirm = "Sewar00123";
	String[] femaleNames = { "Noor", "Layan", "Reem", "Sara", "Maryam", "Tala", "Joud", "Haya", "Rana", "Dana" };

	String[] maleNames = { "ahmad", "omar", "firas", "motasem", "ali", "anas", "khaled", "suhiab", "rame",
			"ibraheem" };
	
	int randNum1 = rand.nextInt(5984);
	int randNum2 = rand.nextInt(198);
	
	int rand1 = rand.nextInt(femaleNames.length);
	int rand2 = rand.nextInt(maleNames.length);
	String randomFirstName = femaleNames[rand1];
	String randomLastName = maleNames[rand2];
	
	
	String TheEmail = randomFirstName + randomLastName + rand1 + rand2 + "@gmail.com";
	String Nameforlogin = randomFirstName + randomLastName + rand1 + rand2;
	String logoutlink = "https://automationteststore.com/index.php?rt=account/logout";

	public void SetupMyTest () {
		
		
		
		driver.get(Website);
		driver.manage().window().maximize();
	}

}
