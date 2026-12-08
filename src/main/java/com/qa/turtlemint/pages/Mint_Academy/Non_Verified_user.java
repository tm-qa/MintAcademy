package com.qa.turtlemint.pages.Mint_Academy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.util.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Non_Verified_user extends TestBase {
    @FindBy(xpath = "//span[text()='Academy']")
    WebElement Academy;
    @FindBy(xpath = "//h3[normalize-space()='Continue Learning']")
    WebElement ContinueLearning;
    @FindBy(xpath = "(//span[@class='view-more-text'][normalize-space()='View More'])[1]")
    WebElement ContinueLearningViewMore;
    @FindBy(xpath = "//h3[text()='Recommended For You']")
    WebElement Recommended;
    @FindBy(xpath = "(//span[@class='view-more-text'][normalize-space()='View More'])[2]")
    WebElement ViewMore;
    @FindBy(xpath = " //h3[normalize-space()='Gyan in 2 mins']")
    WebElement Gyan;
    @FindBy(xpath = "(//span[@class='view-more-text'][normalize-space()='View More'])[3]")
    WebElement GyanintwominViewMore;
    @FindBy(xpath = "(//h3[normalize-space()='Insurance Plan Knowledge Hub'])[1]")
    WebElement InsurancePlanKnowledgeHub ;
    //  @FindBy(xpath = "//h3[text()='Content from our Partners']")
    @FindBy(xpath = "//div[@class='sc-hmdomO crwBMo']//span[@class='view-more-text'][normalize-space()='View More']")
    WebElement InsurancePlanviewmore;
    @FindBy(xpath = "//h3[normalize-space()='Gyan by Turtlemint']")
    WebElement GyanbyTurtlemint ;
    @FindBy(xpath = "(//span[@class='view-more-text'][normalize-space()='View More'])[5]")
    WebElement GyanbyTurtlemintViewmore;
    @FindBy(xpath = "//h3[text()='Real People, Real Stories']")
    WebElement RealPeopleRealStories;
    @FindBy(xpath = "//img[contains(@src,'-desktop.webp')]")
    WebElement Partnerstoryclick;


    @FindBy(xpath = " //span[normalize-space()='Webinar']")
    WebElement Webinar;
    @FindBy(xpath = "//span[normalize-space()='Quiz Center']")
    WebElement QuizCenter;
    @FindBy(xpath = " //span[normalize-space()='Premium Courses']")
    WebElement PremiumCourses;
    @FindBy(xpath = " //span[normalize-space()='Selected Courses']")
    WebElement SelectedCourses;
    @FindBy(xpath = " //span[normalize-space()='Learning Path']")
    WebElement LearningPath;
    @FindBy(xpath = " //span[normalize-space()='All Courses']")
    WebElement Allcourses;
    @FindBy(xpath = " //span[normalize-space()='Real Claim Stories']")
    WebElement Realclaimstories;
    @FindBy(xpath = " //span[normalize-space()='Certification']")
    WebElement Certification;
    @FindBy(xpath = " //span[@class='action-list-title'][normalize-space()='Motor Insurance']")
    WebElement MotorInsurance;

    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='Health Insurance']")
    WebElement HealthInsurance;

    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='Life Insurance']")
    WebElement LifeInsurance;

    @FindBy(xpath = "//span[@class='action-list-title'][normalize-space()='New Age Tools']")
    WebElement NewAgeTools;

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

    public void Academy() throws InterruptedException {
        TestUtil.click(Academy, "Academy clicked");

        Assert.assertEquals(ContinueLearning.getText(), "Continue Learning");
        TestUtil.click(ContinueLearningViewMore, "Continue Learning View more clicked");
        Thread.sleep(5000);
        driver.navigate().back();
        Thread.sleep(5000);

        Assert.assertEquals(Recommended.getText(), "Recommended For You");
        TestUtil.click(ViewMore, "View more clicked");
        Thread.sleep(5000);
        driver.navigate().back();
        Thread.sleep(5000);

        Assert.assertEquals(Gyan.getText(), "Gyan in 2 mins");
        TestUtil.click(GyanintwominViewMore, "Gyan in two min view more clicked");
        Thread.sleep(5000);
        driver.navigate().back();
        Thread.sleep(5000);


        Assert.assertEquals(InsurancePlanKnowledgeHub.getText(),"Insurance Plan Knowledge Hub");
        TestUtil.click(InsurancePlanviewmore," Insurance Plan view more click");
        Thread.sleep(8000);
        driver.navigate().back();
        Thread.sleep(5000);

        Assert.assertEquals(GyanbyTurtlemint.getText(), "Gyan by Turtlemint");
        TestUtil.click(GyanbyTurtlemintViewmore, "Gyan by Turtlemint View more click");
        Thread.sleep(10000);
        driver.navigate().back();
        Thread.sleep(10000);

        Assert.assertEquals(RealPeopleRealStories.getText(), "Real People, Real Stories\nHear from our star digital partners");
        TestUtil.click(Partnerstoryclick, "partner story click");
        Thread.sleep(10000);
        driver.navigate().back();
        Thread.sleep(10000);


    }
    public void ExploreAcademy() throws InterruptedException {
        TestUtil.click(Academy, "Academy clicked");

        TestUtil.click(Webinar, "webinar section Click ");
        Thread.sleep(7000);
        driver.navigate().back();

        TestUtil.click(QuizCenter,"Quiz Center click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(Allcourses,"All courses click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(Realclaimstories, "Real claim stories click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(Certification, "Certification click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(MotorInsurance, "Motor Insurance click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(HealthInsurance, "Health Insurance click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(LifeInsurance, "Life Insurance click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(NewAgeTools, "New Age Tools click");
        Thread.sleep(3000);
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
