package Mint_Acdemy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.pages.Login.LoginPage;
import com.qa.turtlemint.pages.Mint_Academy.Non_Verified_user;
import com.qa.turtlemint.util.TestUtil;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import util.iTestListener;

import java.io.IOException;
@Listeners(iTestListener.class)
@Test(groups = {"Academy","NonVerifiedTest"})

public class NonVerifiedTest extends TestBase {
    public NonVerifiedTest() {
        super();
    }
    String url;
    Non_Verified_user nvu;
    LoginPage lp;
    TestUtil util;

    @BeforeClass
    public void start() throws Exception {
        initialization();
        nvu = new Non_Verified_user();
        lp = new LoginPage();
        util = new TestUtil();
        driver.get(System.getProperty("url"));
        //driver.get(prop.getProperty("URL"));
        Thread.sleep(2000);
        lp.commonLoginElements();
        url = driver.getCurrentUrl();
    }
//    @Test
//    public void login() throws IOException, InterruptedException {
//        lp.commonLoginElements();
//    }

    @Test()
    public void academy() throws IOException, InterruptedException {
        System.out.println(url);
        nvu.Academy();
   }
    @Test()
    public void ExploreAcademy() throws IOException, InterruptedException {
        System.out.println(url);
        nvu.ExploreAcademy();
    }
//    @Test
//    public void PartnerVerify() throws IOException, InterruptedException {
////      driver.get(url);
////        System.out.println(url);
//
//        nvu.VerifyPartner("admin");
//    }


}
