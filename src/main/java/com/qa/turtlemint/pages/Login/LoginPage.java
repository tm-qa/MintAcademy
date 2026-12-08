package com.qa.turtlemint.pages.Login;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.util.LogUtils;
import com.qa.turtlemint.util.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class LoginPage extends TestBase {
    @FindBy(name = "mobileNumber")
    WebElement MobileNumber;

    @FindBy(xpath = "//button[text()='GET OTP']")
    WebElement GetOTP;

    @FindBy(xpath = "//input[@class='OTPInput']")
    WebElement OTPField;

    @FindBy(xpath = " //button[normalize-space()='Verify OTP']")
    WebElement VerifyOTPBtn;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public void commonLoginElements() throws IOException, InterruptedException {
        String strUrl = driver.getCurrentUrl();
        LogUtils.info("Opened Website: " + strUrl);
        TestUtil.sendKeys(MobileNumber,"6999912345", "Mobile Number Entered");
         TestUtil.click(GetOTP, "Get OTP pressed");
         Thread.sleep(5000);
        TestUtil.getLatestOtpFromLogs("6999912345","auth-service-v2-f97984489-pgfd4","sanity");
        Thread.sleep(5000);
         TestUtil.sendKeys(OTPField,"1234","OTP entered");
        TestUtil.click(VerifyOTPBtn,"Verify OTP clicked");
    }


}
