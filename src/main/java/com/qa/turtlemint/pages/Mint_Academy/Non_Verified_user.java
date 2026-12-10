package com.qa.turtlemint.pages.Mint_Academy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.util.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.io.IOException;

public class Non_Verified_user extends TestBase {
    @FindBy(xpath = "//span[text()='Academy']")
    WebElement Academy;
    @FindBy(xpath = "//p[normalize-space()='Continue Learning']")
    WebElement ContinueLearning;
    @FindBy(xpath = "//h3[text()='Continue Learning']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement ContinueLearningViewMore;
    @FindBy(xpath = "//a[text()='Recommended For You']")
    WebElement Recommended;
    @FindBy(xpath = "//h3[text()='Recommended For You']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement RecomndedforyouViewMore;
    @FindBy(xpath = " //a[normalize-space()='Gyan in 2 mins']")
    WebElement Gyan;
    @FindBy(xpath = "//h3[text()='Gyan in 2 mins']/ancestor::div[contains(@class,'sc-dCFHLb dPrZIL')]//button")
    WebElement GyanintwominViewMore;
    @FindBy(xpath = "(//a[normalize-space()='Insurance Plan Knowledge Hub'])[1]")
    WebElement InsurancePlanKnowledgeHub ;
    //  @FindBy(xpath = "//h3[text()='Content from our Partners']")
    @FindBy(xpath = "//h3[text()='Insurance Plan Knowledge Hub']/ancestor::div[contains(@class,'sc-bXCLTC ehTHsW')]//button")
    WebElement InsurancePlanviewmore;
    @FindBy(xpath = "//a[normalize-space()='Gyan by Turtlemint']")
    WebElement GyanbyTurtlemint ;
    @FindBy(xpath = "//h3[text()='Gyan by Turtlemint']/ancestor::div[contains(@class,'sc-iHGNWf dMkdRz')]//button")
    WebElement GyanbyTurtlemintViewmore;
    @FindBy(xpath = "//h3[text()='Real People, Real Stories']")
    WebElement RealPeopleRealStories;
    @FindBy(xpath = "//img[contains(@src,'-desktop.webp')]")
    WebElement Partnerstoryclick;


    @FindBy(xpath = "//span[normalize-space()='Webinar']")
    WebElement Webinar;
    @FindBy(xpath = " //a[normalize-space()='Webinars']")
    WebElement Webinarpage;
    @FindBy(xpath = "//span[normalize-space()='Quiz Center']")
    WebElement QuizCenter;
    @FindBy(xpath = "//a[normalize-space()='Quiz Center']")
    WebElement QuizCenterpage;
    @FindBy(xpath = " //span[normalize-space()='All Courses']")
    WebElement Allcourses;
    @FindBy(xpath = "//a[normalize-space()='All Categories']")
    WebElement AllCategories;
    @FindBy(xpath = " //span[normalize-space()='Real Claim Stories']")
    WebElement Realclaimstories;
    @FindBy(xpath = "//a[normalize-space()='Claim Diaries']")
    WebElement ClaimDiaries;
    @FindBy(xpath = " //span[normalize-space()='Certification']")
    WebElement Certification;
    @FindBy(xpath = "//a[@role='presentation'][normalize-space()='Certification Courses']")
    WebElement CertificationCourses;
    @FindBy(xpath = " //span[@class='action-list-title'][normalize-space()='Motor Insurance']")
    WebElement MotorInsurance;
    @FindBy(xpath = "//a[normalize-space()='Understanding Motor Insurance']")
    WebElement UnderstandingMotorInsurance;

    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='Health Insurance']")
    WebElement HealthInsurance;
    @FindBy(xpath = "//a[normalize-space()='Mastering Health Insurance Plans']")
    WebElement MasteringHealthInsurancePlans;
    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='Life Insurance']")
    WebElement LifeInsurance;
    @FindBy(xpath = "//a[normalize-space()='Mastering Life Insurance Plans']")
    WebElement MasteringLifeInsurancePlans;
    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='New Age Tools']")
    WebElement NewAgeTools;
    @FindBy(xpath = "//a[normalize-space()='New Age Tools for Business']")
    WebElement NewAgeToolsforBusiness;
    @FindBy(xpath = " //button[normalize-space()='Back to Home']")
    WebElement Backtohome ;

    // Verify Partner

    @FindBy(xpath = "//a[@href=\"/account\"]")
    WebElement Accountopen ;

    @FindBy(xpath = " //span[@class='section_status_avf typeCodeundefined']")
    WebElement startKYC ;



    @FindBy(xpath = "//div[normalize-space()='Save and proceed']")
    WebElement saveandproceedcta ;

    @FindBy(xpath = "//div[contains(text(),'Complete KYC')]")
    WebElement CompleteKYCcta ;
    @FindBy(xpath = "//a[normalize-space()='Return to Signzy']")
    WebElement ReturntoSignzycta ;
    @FindBy(xpath = " //button[normalize-space()='Yes']")
    WebElement confirmbuttonYes ;
    @FindBy(xpath = "//div[normalize-space()='Upload Documents']")
    WebElement UploadDocumentscta ;
    @FindBy(xpath = "(//input[@placeholder=\" \"])[2]")
    WebElement PanCard ;

    @FindBy(xpath = "(//input[@name='documentNumber'])[1]")
    WebElement AadhaarCardNumber ;
    @FindBy(xpath = "(//input[@name='displayAddress'])[1]")
    WebElement Address ;

    @FindBy(xpath = "(//input[@name='pincode'])[1]")
    WebElement Pincode ;

    @FindBy(xpath = " //span[normalize-space()='Male']")
    WebElement malebutton ;

    @FindBy(xpath = "(//div[normalize-space()='Save and proceed'])[1]")
    WebElement  saveandproceedctaa;


    @FindBy(xpath = "//span[@class='upload']")
    WebElement UploadyourImage ;

    public Non_Verified_user() {
        PageFactory.initElements(driver, this);
    }

    public void Academy() throws InterruptedException, IOException {
        TestUtil.click(Academy, "Academy clicked");

        TestUtil.click(ContinueLearningViewMore, "Continue Learning View more clicked");
        Assert.assertEquals(ContinueLearning.getText(), "Continue Learning");
        Thread.sleep(5000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(5000);

        TestUtil.click(RecomndedforyouViewMore, "Recommended for you View more clicked");
        Assert.assertEquals(Recommended.getText(), "Recommended For You");
        Thread.sleep(5000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(5000);


        TestUtil.click(GyanintwominViewMore, "Gyan in two min view more clicked");
        Assert.assertEquals(Gyan.getText(), "Gyan in 2 mins");
        Thread.sleep(5000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(5000);


        TestUtil.click(InsurancePlanviewmore," Insurance Plan view more click");
        Assert.assertEquals(InsurancePlanKnowledgeHub.getText(),"Insurance Plan Knowledge Hub");
        Thread.sleep(8000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(5000);


        TestUtil.click(GyanbyTurtlemintViewmore, "Gyan by Turtlemint View more click");
        Assert.assertEquals(GyanbyTurtlemint.getText(), "Gyan by Turtlemint");
        Thread.sleep(10000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(10000);

        Assert.assertEquals(RealPeopleRealStories.getText(), "Real People, Real Stories\nHear from our star digital partners");
        TestUtil.click(Partnerstoryclick, "partner story click");
        Thread.sleep(10000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(10000);


    }
    public void ExploreAcademy() throws InterruptedException, IOException {
        TestUtil.click(Academy, "Academy clicked");

        TestUtil.click(Webinar, "webinar section Click ");
        Assert.assertEquals(Webinarpage.getText(), "Webinars");
        Thread.sleep(7000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(QuizCenter,"Quiz Center click");
        Assert.assertEquals(QuizCenterpage.getText(), "Quiz Center");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(Allcourses,"All courses click");
        Assert.assertEquals(AllCategories.getText(), "All Categories");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(Realclaimstories, "Real claim stories click");
        Assert.assertEquals(ClaimDiaries.getText(), "Claim Diaries");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(Certification, "Certification click");
        Assert.assertEquals(CertificationCourses.getText(), "Certification Courses");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(MotorInsurance, "Motor Insurance click");
        Assert.assertEquals(UnderstandingMotorInsurance.getText(), "Understanding Motor Insurance");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(HealthInsurance, "Health Insurance click");
        Assert.assertEquals(MasteringHealthInsurancePlans.getText(), "Mastering Health Insurance Plans");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(LifeInsurance, "Life Insurance click");
        Assert.assertEquals(MasteringLifeInsurancePlans.getText(), "Mastering Life Insurance Plans");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(NewAgeTools, "New Age Tools click");
        Assert.assertEquals(NewAgeToolsforBusiness.getText(), "New Age Tools for Business");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

//        TestUtil.click(Backtohome, "Click on Back to home cta" );
//        Thread.sleep(3000);

    }
    public void VerifyPartner(String YourFileLocationFolder) throws InterruptedException {
        Thread.sleep(3000);
        TestUtil.click(Accountopen, "Accountopen click");
        Thread.sleep(3000);

        TestUtil.click(startKYC, "startKYC click");
        Thread.sleep(3000);

        String pan = TestUtil.generatePAN();
        TestUtil.sendKeys(PanCard,pan,"Pant card entered");



        TestUtil.click(saveandproceedcta, "save and proceed cta click");
        Thread.sleep(3000);

        TestUtil.click(CompleteKYCcta, "Complete KYC cta click");
        Thread.sleep(3000);

        TestUtil.click(ReturntoSignzycta, "Return to Signzy cta click");
        Thread.sleep(3000);

        TestUtil.click(confirmbuttonYes, "confirm_button Yes cta click");
        Thread.sleep(5000);

        TestUtil.click(UploadDocumentscta, "Upload Documents cta cta click");
        Thread.sleep(3000);

        driver.findElement(By.xpath("(//input[@type='file'])[1]")).sendKeys("/Users/" + YourFileLocationFolder + "/Downloads/imagedocccc.jpg");
//
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys("/Users/" + YourFileLocationFolder + "/Downloads/imagedocccc.jpg");
        Thread.sleep(3000);
        String Mobile = TestUtil.generateRandommobileNo(12);
        TestUtil.sendKeys(AadhaarCardNumber,Mobile ,"Enter 12 digit Aadhar card");

        TestUtil.sendKeys(Address,"pune maharashtea","Address entered");

        TestUtil.sendKeys(Pincode,"400003","Pincode entered");

        TestUtil.click(malebutton, "male button click");
        Thread.sleep(3000);

        TestUtil.click(saveandproceedctaa, "save and proceed ctaa click");
        Thread.sleep(3000);

        driver.findElement(By.xpath(" //div[@class='uploadComponentWrapper']")).sendKeys("/Users/" + YourFileLocationFolder + "/Downloads/imagedocccc.jpg");
        Thread.sleep(5000);



        TestUtil.click(UploadyourImage, "Upload your Image cta click");
        Thread.sleep(3000);

    }
}
