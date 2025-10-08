package org.examples.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class InvalidEmailFormat {
    public static void main(String[] args) {
        System.setProperty("Webdriver.chrome.driver", "src/test/resources/drivers/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.hellobooks.ai/register");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //   driver.manage().timeouts().implicitlyWait(10, TimeUnit.MILLISECONDS);
        driver.findElement(By.id("input_first_name")).sendKeys("Mani");
        driver.findElement(By.id("input_last_name")).sendKeys("U");
        driver.findElement(By.id("input_your_working_email")).sendKeys("foo@bar");
        driver.findElement(By.id("input_password")).sendKeys("MAni@ninja1");
        driver.findElement(By.id("input_confirm_password")).sendKeys("MAni@ninja1");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.xpath("//div[text()='Sign Up']")).click();
        if (driver.findElement(By.id("input_your_working_email-error")).isDisplayed()) {
            System.out.println("Email field Invalid error message is shown");
        } else {
            System.out.println("Email field Invalid error message is not shown");
        }
        String InvalidEmail=(driver.findElement(By.id("input_your_working_email-error")).getText());
        System.out.println("Error message displayed is - "+ InvalidEmail);
        driver.quit();

    }
}