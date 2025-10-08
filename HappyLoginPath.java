package org.examples.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HappyLoginPath {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("Webdriver.chrome.driver", "src/test/resources/drivers/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.hellobooks.ai/");
        Thread.sleep(10000);

//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.id("input_your_working_email")).sendKeys("maniu8@yopmail.com");
        driver.findElement(By.id("input_password")).sendKeys("MAni@ninja1");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("cf-chl-widget-lmpiw"))));
//        driver.findElement(By.id("cf-chl-widget-lmpiw")).click();
//
        Thread.sleep(5000);
        driver.findElement(By.xpath("//div[text()='Sign In']")).click();
        String Url = driver.getCurrentUrl();
        if(Url== "https://dev.hellobooks.ai/onboardingprocess")
            System.out.println("Login Succesfull");
            else
            System.out.println("Login Unsuccessfull Test case failed");


//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
}
