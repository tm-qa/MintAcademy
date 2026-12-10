package com.qa.turtlemint.pages.Ninja_Academy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.util.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.IOException;
import java.time.Duration;


public class Ninja_academy_user extends TestBase {
    @FindBy (xpath="//span[text()='Ninja Academy']")
    WebElement NInjaCta;
//    @FindBy(xpath = "//span[text()='Academy']")
//    WebElement Ninjaacademny;
    @FindBy(xpath = "//h3[text()='Launch360']")
    WebElement Launch360;
    @FindBy(xpath = "//h3[text()='Sales Skills']")
    WebElement SalesSkills;
    @FindBy(xpath = "//h3[text()='Life Insurance Product Training']")
    WebElement LifeInsuranceProductTraining;
    @FindBy(xpath = "//h3[text()='Health Insurance Product Training']")
    WebElement HealthInsuranceProductTraining;
    @FindBy(xpath = "//h3[text()='Other Financial Products']")
    WebElement OtherFinancialProducts;
    @FindBy(xpath = "//h3[text()='How to use Turtlemintpro']")
    WebElement HowtouseTurtlemintpro;
    @FindBy(xpath = "//h3[text()='HR & Compliance']")
    WebElement HRandCompliance;

    @FindBy(xpath = "//h3[text()='Launch360']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement Launch360ViewMore;
    @FindBy(xpath = "//h2[normalize-space()='Mandatory Courses']")
    WebElement MandatoryCoursespagecheck;
    @FindBy(xpath = "//h3[text()='Sales Skills']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement SalesSkillsViewMore;
    @FindBy(xpath = "//h2[normalize-space()='Increase your Sales']")
    WebElement IncreaseyourSales;
    @FindBy(xpath = "//h3[text()='Life Insurance Product Training']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement LifeInsuranceProductTrainingViewMore;
    @FindBy(xpath = "//h2[normalize-space()='Product Training: Life Insurance']")
    WebElement ProductTrainingLifeInsurance;
    @FindBy(xpath = "//h3[text()='Health Insurance Product Training']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement HealthInsuranceProductTrainingViewMore;
    @FindBy(xpath = "//h2[normalize-space()='Product Training: Health Insurance']")
    WebElement ProductTrainingHealthInsurance;
    @FindBy(xpath = "//h3[text()='Other Financial Products']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement OtherFinancialProductsViewMore;
    @FindBy(xpath = "//h2[normalize-space()='Other Financial Products']")
    WebElement OtherFinancialProductspage;
    @FindBy(xpath = "//h3[text()='How to use Turtlemintpro']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement HowtouseTurtlemintproViewMore;
    @FindBy(xpath = "//h2[normalize-space()='How to use TurtlemintPro']")
    WebElement HowtouseTurtlemintproPage;
    @FindBy(xpath = "//h3[text()='HR & Compliance']/ancestor::div[contains(@class,'hzhJZQ kkVFjc')]//button")
    WebElement HRAndComplianceViewMore;
    @FindBy(xpath = "//h2[normalize-space()='HR & Compliance']")
    WebElement HRandCompliancepage;

    @FindBy(xpath = "//span[normalize-space()='Downloadables']")
    WebElement Downloadables;
    @FindBy(xpath = "//div[text()='Downloadables']")
    WebElement Downloadablespage;
    @FindBy(xpath = "//span[normalize-space()='Certification']")
    WebElement Certification;
    @FindBy(xpath = "//h3[normalize-space()='Explore Certification Courses']")
    WebElement CertificationPage;
    @FindBy(xpath = "//a[normalize-space()='Certificate Downloads']")
    WebElement CertificateDownloads;
    @FindBy(xpath = "//h2[normalize-space()='Certification Courses Certificates']")
    WebElement CertificationCoursesCertificatesdownload;
    @FindBy(xpath = "//span[normalize-space()='All Courses']")
    WebElement AllCourses;
    @FindBy(xpath = "//h2[normalize-space()='All Categories']")
    WebElement AllCategoriespage;
    @FindBy(xpath = "//span[normalize-space()='Webinar']")
    WebElement Webinar;
    @FindBy(xpath = "//h2[normalize-space()='Webinars']")
    WebElement Webinarspage;
    @FindBy(xpath = "//span[normalize-space()='My Courses & Trainings']")
    WebElement MyCoursesTrainings;
    @FindBy(xpath = "(//h2[contains(text(),'My Courses & Trainings')])[2]")
    WebElement MyCoursesandTrainingspage;
    @FindBy(xpath = "//span[text()='Not Completed']")
    WebElement NotCompletedFilter;

    @FindBy(xpath = "//span[text()='Completed']")
    WebElement CompletedFilter;

    @FindBy(xpath = "//option[@value ='Due First']")
    WebElement DueFirstFilter;

    @FindBy(xpath = "//option[@value ='Recently Assigned']")
    WebElement RecentlyAssignedFilter;

    public Ninja_academy_user() {
        PageFactory.initElements(driver, this);
    }
    public void NinjaAcademy() throws InterruptedException, IOException {
        TestUtil.click(NInjaCta, "Ninja Academy cta clicked");

       // Assert.assertEquals(Launch360.getText(), "Launch360");
        TestUtil.click(Launch360ViewMore, "View more clicked");
        Assert.assertEquals(MandatoryCoursespagecheck.getText(), "Mandatory Courses");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

      //  Assert.assertEquals(SalesSkills.getText(), "Sales Skills");
        TestUtil.click(SalesSkillsViewMore, "View more clicked");
        Assert.assertEquals(IncreaseyourSales.getText(), "Increase your Sales");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

      //  Assert.assertEquals(LifeInsuranceProductTraining.getText(), "Life Insurance Product Training");
        TestUtil.click(LifeInsuranceProductTrainingViewMore, "View more clicked");
        Assert.assertEquals(ProductTrainingLifeInsurance.getText(), "Product Training: Life Insurance");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

      //  Assert.assertEquals(HealthInsuranceProductTraining.getText(), "Health Insurance Product Training");
        TestUtil.click(HealthInsuranceProductTrainingViewMore, "View more clicked");
        Assert.assertEquals(ProductTrainingHealthInsurance.getText(), "Product Training: Health Insurance");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

      //  Assert.assertEquals(OtherFinancialProducts.getText(), "Other Financial Products");
        TestUtil.click(OtherFinancialProductsViewMore, "View more clicked");
        Assert.assertEquals(OtherFinancialProductspage.getText(), "Other Financial Products");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

       // Assert.assertEquals(HowtouseTurtlemintpro.getText(), "How to use Turtlemintpro");
        TestUtil.click(HowtouseTurtlemintproViewMore, "View more clicked");
        Assert.assertEquals(HowtouseTurtlemintproPage.getText(), "How to use TurtlemintPro");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

       // Assert.assertEquals(HRandCompliance.getText(), "HR & Compliance");
        TestUtil.click(HRAndComplianceViewMore, "View more clicked");
        Assert.assertEquals(HRandCompliancepage.getText(), "HR & Compliance");
        Thread.sleep(2000);
        TestUtil.getScreenShot();
        driver.navigate().back();

    }
    public void NinjaExploreAcademy() throws InterruptedException, IOException {
        TestUtil.click(NInjaCta, "Ninja Academy cta clicked");

        TestUtil.click(Downloadables, "Downloadables section Click");
        Assert.assertEquals(Downloadablespage.getText(), "Downloadables");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(3000);

        TestUtil.click(Certification, "Certification section Click");
        Assert.assertEquals(CertificationPage.getText(), "Explore Certification Courses");
        Thread.sleep(3000);
        TestUtil.getScreenShot();

        TestUtil.click(CertificateDownloads, "CertificateDownloads page Click");
        Assert.assertEquals(CertificationCoursesCertificatesdownload.getText(), "Certification Courses Certificates");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();
        Thread.sleep(3000);

        TestUtil.click(AllCourses, "All Courses section Click");
        Assert.assertEquals(AllCategoriespage.getText(), "All Categories");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(Webinar, "Webinar section Click");
        Assert.assertEquals(Webinarspage.getText(), "Webinars");
        Thread.sleep(3000);
        TestUtil.getScreenShot();
        driver.navigate().back();

        TestUtil.click(MyCoursesTrainings, "MyCoursesTrainings section Click");
        Assert.assertEquals(MyCoursesandTrainingspage.getText(), "My Courses & Trainings");
        Thread.sleep(3000);
        TestUtil.getScreenShot();

        TestUtil.click(NotCompletedFilter, "Not Completed");
        Thread.sleep(3000);
        TestUtil.getScreenShot();

        TestUtil.click(CompletedFilter, "Completed");
        Thread.sleep(5000);
        TestUtil.getScreenShot();

        TestUtil.click(DueFirstFilter, "Due First");
        Thread.sleep(3000);
        TestUtil.getScreenShot();

        TestUtil.click(RecentlyAssignedFilter, "Recently Assigned");
        Thread.sleep(3000);
        TestUtil.getScreenShot();

    }

    public void verifyAllCourseFilters() {
        TestUtil.click(NInjaCta, "Ninja Academy cta clicked");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        By filterDropdown = By.xpath(
                "//select[.//option[@value='All Courses'] " +
                        "and .//option[@value='In-progress'] " +
                        "and .//option[@value='Mandatory'] " +
                        "and .//option[@value='Overdue']]"
        );

        String[] filters = {
                "All Courses",
                "In-progress",
                "Mandatory",
                "Overdue"
        };

        for (String filter : filters) {

            try {
                WebElement dropdown = wait.until(
                        ExpectedConditions.elementToBeClickable(filterDropdown)
                );

                Select select = new Select(dropdown);

                // Select filter
                select.selectByVisibleText(filter);

                // Verify selected value
                wait.until(driver -> {
                    Select currentSelect =
                            new Select(driver.findElement(filterDropdown));

                    return currentSelect.getFirstSelectedOption()
                            .getText()
                            .trim()
                            .equals(filter);
                });

                System.out.println(filter + " - present");

            } catch (Exception e) {

                System.out.println(filter + " - failed");
            }
        }
    }

}
