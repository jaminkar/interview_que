package interview_questions;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Waits {
	
	public static void main() {

	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	
	
	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("myDynamicElement")));
	WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(By.xpath("//*[@id='someVisibleXpath']")));
	WebElement element = wait.until(ExpectedConditions.alertIsPresent((By.cssSelector(".someCssClass")));
	boolean presentElement = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy("Present Text", "Expected Text")));
	boolean titleIsCorrect = wait.until(ExpectedConditions.titleContains("Title"));
	
	
	boolean isConditionMet = wait.until(new Function<WebDriver, Boolean>()
			public Boolean apply(WebDriver driver) {
		
		WebElement spinner = driver.findElement(By.id("LoadingSpinner"));
		return !spinner.isDisplayed();
	}
	});
	
	if(isConditionMet)
	{
		System.out.println("The Loading Spinner is Disappeared, we can proceed with next step");
	}
	
	Wait<WebDriver> wait = new FluentWait<>(driver)
			.withTimeout(Duration.ofSeconds(5))
			.pollingEvery(Duration.ofSeconds(5))
			.ignoring(NoSuchElementException.class);
	
	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("SubmitBtn")));
	
	element.click();
	
	Wait<WrbDriver> wait = new FluentWait<>(driver)
							.withTimeout(Duration.ofSeconds(30))
							.pollingEvery(Duration.ofSeconds(3))
							.ignoring(NoSuchElementException.class);
	WevElement element = wait.until(ExpectedConditions.visibilityOf(By.xpath("//tagname[@attribute='value']")));
	
	element.click();
	
	driver.manage().timeouts().implicitlyWait(Duratio.ofSeconds(10));
	
	WebElement element21 = wait.until(ExpectedConditions.visibilityOf(By.xpath("//tagname[@attribute='value']")));
	Webelement element22 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("oer")));
	Webelement element23 = wait.until(ExpectedConditions.alertIsPresent(By.className("sjwje")));
	WebElement element24 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.id("name")));
	boolean element25 = wait.until(ExpectedConditions.titleContains("expected","Actual"));
	
	
	Wait<WebDriver> wait01 = new FluentWait<>(driver)
								.withTimeout(Duration.ofSeconds(30)
								.pollingEvery(Duration.ofSeconds(3)
								.ignoring(NoSuchElemnetException.class);
	WebElement element = wait.until(ExpectedConditions.visibilityOf(By.name("Heeresh")));
    element.click();
    
    
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    
    Wait<WebDriver> wait02 = new FluentWait<>(driver)
    						.withTimeout(Duration.ofSeconds(30)
    						.pollingEvery(Duration.ofSeconds(3))
    						.ignoring(NoSuchElementException.class);
    						
	WebElement element01 = wait.until(ExpectedConditions.visibilityOf(By.cssSelector("xyz")));
	WebElement element02 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("\\tagname[@attribute='value']")));
	WebElement element02 = wait.until(ExpectedConditions.alertIsPresent(By.id("xyz")));
	boolean presenceOfElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(".com")));
	boolean title01 = wait.until(ExpectedConditions.titleIs("Present","Expected"));
	
	Thread.sleep(5000);
	
	
	deiver.manage().timeout().implicitlyWait(Duration.ofSeconds(3));
	WebElement element021 = wait.until(ExpectedConditions.visibilityOfAllElement(By.partialLinkText("xyz")));
	
	Wait<WebDriver> Fwait = new FluentWait<>(driver)
							.withTimeout(Duration.ofSeconds(30))
							.pollingEvery(Duration.ofSeconds(30))
							.ignoring(NoSuchElementException.class);
	
	
								
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
