package com.sft.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.*;

import java.sql.SQLOutput;

public class Steps {


    @Given("User on landing page")
    public void user_on_landing_page() {
        System.out.println("landing page");
    }

    @When("User enters username and password")
    public void user_enters_username_and_password() {
        System.out.println("username and password");
    }

    @When("User clicks on signin")
    public void user_clicks_on_signin() {
        System.out.println("signin button");
    }

    @Then("User in welcome page")
    public void user_in_welcome_page() {
        System.out.println("Welcome page");
    }

    @When("User Enters {string} and {string}")
    public void userEntersAnd(String Username, String Password) {
        System.out.println(Username);
        System.out.println(Password);
    }


}
