package ReeloPackage;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class MyDemo {

	public static void main(String[] args) throws InterruptedException {
		// Setting Chrome Driver property
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\panig\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//Initialising browser reference
		WebDriver driver = new ChromeDriver();
		//maximizing the window
		driver.manage().window().maximize();
		//Poviding implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//navigating to Reelo Web Page
		driver.get("https://dev.reelo.io/login");
		
		
		//Logging into Reelo
		driver.findElement(By.id("email")).sendKeys("panigrahisandeep24@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Sandeep@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		Thread.sleep(3000);
		
		//Accessing The Campaigns Module
		WebElement campaignMenu = driver.findElement(By.xpath("//span[text()='Campaigns']"));
		campaignMenu.click();
		
		Thread.sleep(3000);
		//clicking pre-defined campaign template
		WebElement onamCard = driver.findElement(By.xpath("//img[@src='https://reelo-assets.s3.ap-south-1.amazonaws.com/static/campaigns/templates/banners/wlg6DScreenshot 2025-07-28 155653.png']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", onamCard);
		
		Thread.sleep(3000);
		//proceed with the configuration steps
		WebElement proceedClick = driver.findElement(By.xpath("//span[text()='Customise and Send']"));
		proceedClick.click();
		
		Thread.sleep(4000);
		//select SMS as the sole communication channel
		WebElement emailCheckBox = driver.findElement(By.xpath("(//input[@type='checkbox'])[3]"));
		emailCheckBox.click();
		
		Thread.sleep(4000);
		//Clicking on Next Button
		WebElement nextButton = driver.findElement(By.xpath("//button[@type='submit']"));
		nextButton.click();
		
		Thread.sleep(4000);
		//provide a custom campaign title of your choice.
		WebElement titleTextBox = driver.findElement(By.xpath("//input[@placeholder='Enter Title']"));
		titleTextBox.sendKeys(Keys.CONTROL + "a");  // select all
		Thread.sleep(2000);
		titleTextBox.sendKeys(Keys.DELETE);        // delete
		Thread.sleep(2000);
		titleTextBox.sendKeys("Onam the Festival Of Joy");
		
		Thread.sleep(3000);
		//Again Clicking on Next Button
		WebElement nextButton2 = driver.findElement(By.xpath("//button[@type='submit']"));
		nextButton2.click();
		
		Thread.sleep(3000);
		//under campaign terms, input your own phone number as the designated contact number.
		WebElement contactNumberTxtBox = driver.findElement(By.xpath("//span[@class='filler']"));
		String actNumber = contactNumberTxtBox.getText();
		String expNumber = "8455879291";
		if(actNumber.equals(expNumber)) {
			WebElement nextButton3 = driver.findElement(By.xpath("//button[@type='submit']"));
			nextButton3.click();
		}
		
		
		////Uploading Logo and clicking on next button
		Thread.sleep(2000);
		//Uploading the logo
		// Locate the upload file input
		WebElement uploadInput = driver.findElement(By.xpath("//input[@id='logo-upload']"));

		// Send the absolute file path
		uploadInput.sendKeys("C:\\Users\\panig\\git\\repository\\ReeloProject\\src\\Images\\Logo.jpeg");
		
		Thread.sleep(3000);
		//clicking on save button
		driver.findElement(By.xpath("//span[text()='Save']")).click();
		
		//clicking on next button
		Thread.sleep(3000);
		WebElement nextButton4 = driver.findElement(By.xpath("//button[@type='submit']"));
		nextButton4.click();
		
		
		////modify the SMS content to include your name within the message body////
		// Locate the first span of message body
		WebElement messageBody = driver.findElement(By.xpath("//span[@contenteditable='true' and text()='Treat your family']"));

		// Clearing existing text using keyboard
		messageBody.click();  // focus the span
		Thread.sleep(2000);
		messageBody.sendKeys(Keys.CONTROL + "a");  // select all
		Thread.sleep(2000);
		messageBody.sendKeys(Keys.DELETE); // delete text

		Thread.sleep(3000);
		// Now sending new value
		messageBody.sendKeys("Sandeep, treat your friends");
		
		Thread.sleep(2000);
		//Now Clicking on Next Button to Proceed
		WebElement nextButton5 = driver.findElement(By.xpath("//button[@type='submit']"));
		nextButton5.click();
		
		Thread.sleep(2000);
		////enter your phone number and trigger the 'Test the campaign' action.
		//checking the existing phone number same or not if same clicking on text campaign
		WebElement phoneNumberTxtBox = driver.findElement(By.xpath("//input[@id='number']"));
		String actPhoneNumber = phoneNumberTxtBox.getAttribute("value");
		if(actPhoneNumber.equals(expNumber)) {
			//finding test campaign button and clicking it
			WebElement testCampaignBtn = driver.findElement(By.xpath("//span[text()='Test campaign']"));
			testCampaignBtn.click();
		}
		
		///Verify receipt of the SMS on your device.Upon completion, select Save and Exit.
		WebElement saveAndExitBtn = driver.findElement(By.xpath("//button[text()='Save and exit']"));
		saveAndExitBtn.click();
		
		////Delete the draft
		//Clicking edit and delete toggle element
		WebElement editAndDeleteBtn = driver.findElement(By.xpath("//img[@title='Edit or Delete Campaign']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", editAndDeleteBtn);
		
		Thread.sleep(2000);
		//clicking  on delete
		WebElement deleteBtn = driver.findElement(By.xpath("//span[text()='Delete']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteBtn);
		Thread.sleep(2000);
		//alert popus arises and trying to confirm
		WebElement confirmDeleteBtn = driver.findElement(By.xpath("//button[text()='Delete draft']"));
		confirmDeleteBtn.click();
		
		
		//Closing the browser
		driver.quit();
	}

}
