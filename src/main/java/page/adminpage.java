	package page;
	
	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class adminpage {
	    private WebDriver driver;
	    private WebDriverWait wait;
	
	    private By adminmenu = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span");
	    private By addbtn = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
	    private By userrolebox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div");
	    private By employeenamebox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/div/div[2]/div/div/input");
	    private By statusbox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]");
	    private By usernamebox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input");
	    private By passwordbox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input"); // fixed to input
	    private By confirmpasswordbox = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input");
	    private By clicksave = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
	
	    public adminpage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	
	    public void clickadmin() {
	        wait.until(ExpectedConditions.elementToBeClickable(adminmenu)).click();
	    }
	
	    public void clickaddbtn() {
	        wait.until(ExpectedConditions.elementToBeClickable(addbtn)).click();
	    }
	
	    public void userrolebox(String rolename) {
	        // Click the dropdown input field to open the list
	        wait.until(ExpectedConditions.elementToBeClickable(userrolebox)).click();

	        // Use dynamic XPath to target the specific role option by its text
	        By option = By.xpath("//div[@role='listbox']//span[text()='" + rolename + "']");

	        // Wait until the option is visible and then click it
	        wait.until(ExpectedConditions.visibilityOfElementLocated(option)).click();
	    }
	    
	    public void employeeename(String employeename) {
	        // 1. Click and send keys to the input field
	        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(employeenamebox));
	        inputField.click();
	        inputField.sendKeys(employeename);
	        
	        // 2. Add a tiny hard sleep to allow the AJAX dropdown to load options in the DOM
	        try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }

	        // 3. Loosened XPath: Grab the very first option that pops up inside the dropdown box
	        By generalOption = By.xpath("//div[@role='listbox']//div[@role='option'][1]");
	        
	        // 4. Click the visible option
	        wait.until(ExpectedConditions.elementToBeClickable(generalOption)).click();
	    }
 
	    public void statusbox(String status) {
	        // Click the dropdown field to open the list
	        wait.until(ExpectedConditions.elementToBeClickable(statusbox)).click();
	        
	        // Dynamic relative XPath that finds the status option inside the active dropdown list
	        By option = By.xpath("//div[@role='listbox']//span[text()='" + status + "']");
	        
	        // Wait until the option is clickable and select it
	        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
	    }

	
	    public void username(String username) {
	    	wait.until(ExpectedConditions.elementToBeClickable(usernamebox)).sendKeys(username);
	    }
	
	    public void passpord(String password) {
	    	wait.until(ExpectedConditions.elementToBeClickable(passwordbox)).sendKeys(password);
	    }
	
	    public void Cpasspord(String cpassword) {
	    	wait.until(ExpectedConditions.elementToBeClickable(confirmpasswordbox)).sendKeys(cpassword);
	    }
	
	    public void savebtn() {
	        wait.until(ExpectedConditions.elementToBeClickable(clicksave)).click();
	    }
	}


