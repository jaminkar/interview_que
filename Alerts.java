package interview_questions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Alerts {
	
	WebDriver driver = new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    Alert SimpleAlert = wait.until(ExpectedConditions.alertIsPresent());
    
    String AlertText = SimpleAlert.getText();
    System.out.println("Simple Alert Text:" + alertText);
    simpleAlert.accept();
    
    
    driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
    Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
    
    promptAlert.sendKeys("Test Input"); //enter the text and accept the prompt
    promptAlert.accept();
    

}
