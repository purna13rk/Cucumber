package com.sft.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hooks {


    static WebDriver driver;


    @BeforeAll
    public static void launch() {
        driver = new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/");
        System.out.println(driver.getCurrentUrl());
        driver.manage().window().maximize();
    }

    @Before
    public static void beforeScenario() {
        System.out.println("Before Every Scenario");
    }

    @BeforeStep
    public static void beforeEveryStep() {
        System.out.println("Before Every Step");
    }
}
