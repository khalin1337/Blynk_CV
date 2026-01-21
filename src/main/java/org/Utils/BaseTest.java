package org.Utils;
import com.codeborne.selenide.Selenide;
import org.testng.annotations.*;

import static com.codeborne.selenide.Selenide.*;

public class BaseTest {

    @BeforeMethod
    public void SetUP(){
        open(Constants.URL);
        Selenide.sleep(2000);
    }
    @AfterMethod
    public void TearDown(){
        closeWebDriver();
    }
}
