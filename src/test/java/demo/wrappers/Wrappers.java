package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    WebDriver driver;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
    }
    // 1. Method to open/load google form

    public void openUrl(String url) {
        driver.get(url);
    }

    // 2. Method to enter data

    public void enterText(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    // 3. Click method

    public void click(By locator) {
        driver.findElement(locator).click();
    }
    

    //4. Extract text method

    public String getText(By locator) {
        return driver.findElement(locator).getText();
    }
   
    //5. Method to select experience radio button

    public void radioBtnClick(By locator,String radioBtnText){

    List<WebElement> elements=driver.findElements(locator);
    for(WebElement element: elements){
        if(element.getText().trim().equals(radioBtnText)){
            element.click();
            break;
        }
    }
    }
   
    //6. Method to select checkbox

   public void checkBoxClick(By locator, String checkBoxText){

    List<WebElement> elements= driver.findElements(locator);

    for(WebElement element: elements){
        if(element.getText().trim().equals(checkBoxText)){
            element.click();
        }
    }
   }
   
   //Method to select value from dropdown
   
   public void dropDownClick(By locator, String value){

    List<WebElement> elements= driver.findElements(locator);

    for(WebElement element: elements){
        if(element.getText().trim().equals(value)){
            element.click();
        }
    }
   }
   
   // Method to wait for the element to appear
   
   public void waitForElement(By locator) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}

}
