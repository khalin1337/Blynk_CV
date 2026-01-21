package org.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class MainPage {

private final SelenideElement mainPage = $(By.xpath("//h2"));

public  boolean isMainPageVisible() {
    return mainPage.is(Condition.visible);
}
}
