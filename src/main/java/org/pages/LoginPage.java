package org.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final SelenideElement emailField = $(By.xpath("//input[@id='email']"));
    private final SelenideElement passwordField = $(By.xpath("//input[@id='password']"));
    private final SelenideElement errorMessage = $(By.xpath("//div[contains(@class,'error') and text()]"));
    private final SelenideElement logInButton = $(By.xpath("//button[@type='submit']"));

    public void clickLogInButton() {
        logInButton.click();
        Selenide.sleep(2000);
    }

    public boolean isEmailFieldVisible() {
        return emailField.is(Condition.visible);
    }

    public boolean isPasswordFieldVisible() {
        return passwordField.is(Condition.visible);
    }

    public boolean isErrorVisible() {
        return errorMessage.is(Condition.visible);
    }

    public boolean isErrorMessageCorrect(String message) {
        return errorMessage.text().contains(message);
    }

    public void typePassword(String password) {
        passwordField.type(password);
    }

    public void typeEmail(String email) {
        emailField.type(email);
    }
}
