import org.Utils.BaseTest;
import org.Utils.Constants;
import org.pages.Pages;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
        Assert.assertTrue(Pages.loginPage().isEmailFieldVisible() || Pages.loginPage().isPasswordFieldVisible(),
                "email field or password field is not visible");

        Pages.loginPage().typeEmail(Constants.EMAIL);
        Pages.loginPage().typePassword(Constants.Password);

        Assert.assertFalse(Pages.loginPage().isErrorVisible(),
                "Error in email or password");

        Pages.loginPage().clickLogInButton();

        Assert.assertTrue(Pages.mainPage().isMainPageVisible(),
                "Main page is not loaded");
    }
    @Test
    public void loginWithEmptyEmailTest() {
        Assert.assertTrue(Pages.loginPage().isEmailFieldVisible() || Pages.loginPage().isPasswordFieldVisible(),
                "email field or password field is not visible");

        Pages.loginPage().typePassword(Constants.Password);

        Assert.assertFalse(Pages.loginPage().isErrorVisible(),
                "Error in email or password");

        Pages.loginPage().clickLogInButton();

        Assert.assertTrue(Pages.loginPage().isErrorVisible(),
                "Error is not visible");
        Assert.assertTrue(Pages.loginPage().isErrorMessageCorrect("Please input your email"));
    }
}
