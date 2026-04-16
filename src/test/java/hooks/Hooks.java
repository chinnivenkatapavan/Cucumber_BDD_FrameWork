package hooks;

import com.askomdch.base.BasePage;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

public class Hooks extends BasePage {

    @Before
    public void setUp(){
        setDriver("chrome","https://askomdch.com/");
    }

    @After
    public void tearDown(){
        quitDriver();
    }

}
