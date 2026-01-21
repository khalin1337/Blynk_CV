package org.pages;

public class Pages {

    private static LoginPage loginPage;
    private static MainPage mainPage;

    public static LoginPage loginPage(){
        if(loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public static MainPage mainPage(){
        if(mainPage == null) {
            mainPage = new MainPage();
        }
        return mainPage;
    }
}
