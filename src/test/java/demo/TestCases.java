package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    
    @Test
    public void testCase01() throws InterruptedException {
         

        wrapper = new Wrappers(driver);

        // Open/load the google form 

        System.out.println("Navigating to the Google Form");

        wrapper.openUrl("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        //Thread.sleep(3000);

        wrapper.waitForElement(By.xpath("(//input[@type='text'])[1]")); //Webdriver wait

        // 1. Enter the Name

        wrapper.enterText(By.xpath("(//input[@type='text'])[1]"), "Crio Learner");
        Thread.sleep(2000);

        System.out.println("Entered the name");

        // 2. Enter the text with epoch time

        long epoch = System.currentTimeMillis() / 1000;
        String message = "I want to be the best QA Engineer! " + epoch;

        wrapper.enterText(By.xpath("//textarea[contains(@class,'tL9Q4c')]"), message);
        Thread.sleep(2000);

        System.out.println("Answered the question");

        // 3. Selecting experience radio button

        wrapper.radioBtnClick(By.xpath("//div[@class='oyXaNc']//span[contains(@class,'OvPDhc')]"),"0 - 2");
        Thread.sleep(2000);


        System.out.println("Experience radio button selected");

        // 4. Selecting the checkbox options

        wrapper.checkBoxClick(By.xpath("//div[@class='eBFwI']"),"Java");
        Thread.sleep(1000);

        wrapper.checkBoxClick(By.xpath("//div[@class='eBFwI']"),"Selenium");
        Thread.sleep(1000);

        wrapper.checkBoxClick(By.xpath("//div[@class='eBFwI']"),"TestNG");
        Thread.sleep(1000);

        System.out.println("Selected the proper options");

       // 5. click on Dropdown and select value.

        wrapper.click(By.xpath("//div[contains(@class,'DEh1R')]"));
        //Thread.sleep(5000);//wait for the options to appear
        wrapper.waitForElement(By.xpath("//div[@class='OA0qNb ncFHed QXL7Te']//span[not(contains(text(),'Choose'))]"));
        wrapper.dropDownClick(By.xpath("//div[@class='OA0qNb ncFHed QXL7Te']//span[not(contains(text(),'Choose'))]"),"Ms");
        Thread.sleep(2000);

        System.out.println("Selected proper value");
       
      // 6. Enter date 

        LocalDate date = LocalDate.now().minusDays(7);
        String formattedDate = date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        wrapper.enterText(By.xpath("//input[@type='date']"), formattedDate);
        Thread.sleep(2000);

        System.out.println("Entered the date");

        // 7. Enter the time 07:30

        wrapper.enterText(By.xpath("//input[@aria-label='Hour']"),"07");
        wrapper.enterText(By.xpath("//input[@aria-label='Minute']"),"30");

        Thread.sleep(2000);

        System.out.println("Entered the time");

      // 8. Submit the form 

         wrapper.click(By.xpath("//span[text()='Submit']"));
         Thread.sleep(3000);

         System.out.println("Submitted the Google Form");

        // 9. Verify if the success message is displayed

         String successMsg = wrapper.getText(By.xpath("//div[contains(@class,'vHW8K')]"));
         System.out.println(successMsg);
    }


    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}