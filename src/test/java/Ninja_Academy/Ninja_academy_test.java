package Ninja_Academy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.pages.Login.Ninja_Login;
import com.qa.turtlemint.pages.Ninja_Academy.Ninja_academy_user;
import com.qa.turtlemint.util.TestUtil;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import util.iTestListener;

import java.io.IOException;

@Listeners(iTestListener.class)
@Test(groups = {"Academy","Ninja_academy"})
public class Ninja_academy_test extends TestBase {

    public Ninja_academy_test() {
        super();
    }

    TestUtil util;
    Ninja_Login login;
    Ninja_academy_user NinjaAcademy;
    String url;

    @BeforeMethod
    public void start() throws Exception {
        initialization();
        util = new TestUtil();

        login = new Ninja_Login();
        NinjaAcademy = new Ninja_academy_user();
        driver.get(System.getProperty("ninjaurl"));
//        driver.get(prop.getProperty("ninjaurl"));
        Thread.sleep(2000);
        login.NinjaLogin();
        url = driver.getCurrentUrl();
    }

    @Test
    public void Academy() throws InterruptedException, IOException {
        NinjaAcademy.NinjaAcademy();
    }
    @Test
    public void ExploreAcademy() throws InterruptedException, IOException {
        NinjaAcademy.NinjaExploreAcademy();
    }
    @Test
    public void verifyAllCourseFilters() throws InterruptedException {
        NinjaAcademy.verifyAllCourseFilters();
    }
}



