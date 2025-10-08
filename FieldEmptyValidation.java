package org.examples.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.tracing.opentelemetry.SeleniumSpanExporter;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;


        public class FieldEmptyValidation {
            public static void main(String[] args) {
                System.setProperty("Webdriver.chrome.driver", "src/test/resources/drivers/chromedriver.exe");
                WebDriver driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.get("https://dev.hellobooks.ai/register");
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

                driver.findElement(By.xpath("//div[text()='Sign Up']")).click();

                if (driver.findElement(By.id("input_first_name-error")).isDisplayed()) {
                    System.out.println("First name field empty error message is readable");
                } else {
                    System.out.println("First name field empty error message is not readable");
                }
                    if (driver.findElement(By.id("input_last_name-error")).isDisplayed()) {
                        System.out.println("Last name field empty error message is readable");
                    } else {
                        System.out.println("Last name field empty error message is not readable");
                    }
                        if (driver.findElement(By.id("input_your_working_email-error")).isDisplayed()) {
                            System.out.println("Email field empty error message is readable");
                        } else {
                            System.out.println("Email field empty error message is not readable");
                        }
                            if (driver.findElement(By.id("input_password-error")).isDisplayed()) {
                                System.out.println("Password field empty error message is readable");
                            } else {
                                System.out.println("Password field empty error message is not readable");

                            }
                        }
                    }

