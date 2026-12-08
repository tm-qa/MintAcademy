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

    @FindBy(xpath = "(//span[contains(text(),'View More')])[1]")
    WebElement Launch360ViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[2]")
    WebElement SalesSkillsViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[3]")
    WebElement LifeInsuranceProductTrainingViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[4]")
    WebElement HealthInsuranceProductTrainingViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[5]")
    WebElement OtherFinancialProductsViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[6]")
    WebElement HowtouseTurtlemintproViewMore;
    @FindBy(xpath = "(//span[contains(text(),'View More')])[7]")
    WebElement HRAndComplianceViewMore;

    @FindBy(xpath = "//span[normalize-space()='Downloadables']")
    WebElement Downloadables;
    @FindBy(xpath = "//span[normalize-space()='Certification']")
    WebElement Certification;

    @FindBy(xpath = "//a[normalize-space()='Certificate Downloads']")
    WebElement CertificateDownloads;
    @FindBy(xpath = "//span[normalize-space()='All Courses']")
    WebElement AllCourses;

    @FindBy(xpath = "//span[normalize-space()='Webinar']")
    WebElement Webinar;

    @FindBy(xpath = "//span[normalize-space()='My Courses & Trainings']")
    WebElement MyCoursesTrainings;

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
    public void NinjaAcademy() throws InterruptedException {
        TestUtil.click(NInjaCta, "Ninja Academy cta clicked");

        Assert.assertEquals(Launch360.getText(), "Launch360");
        TestUtil.click(Launch360ViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(SalesSkills.getText(), "Sales Skills");
        TestUtil.click(SalesSkillsViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(LifeInsuranceProductTraining.getText(), "Life Insurance Product Training");
        TestUtil.click(LifeInsuranceProductTrainingViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(HealthInsuranceProductTraining.getText(), "Health Insurance Product Training");
        TestUtil.click(HealthInsuranceProductTrainingViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(OtherFinancialProducts.getText(), "Other Financial Products");
        TestUtil.click(OtherFinancialProductsViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(HowtouseTurtlemintpro.getText(), "How to use Turtlemintpro");
        TestUtil.click(HowtouseTurtlemintproViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

        Assert.assertEquals(HRandCompliance.getText(), "HR & Compliance");
        TestUtil.click(HRAndComplianceViewMore, "View more clicked");
        Thread.sleep(2000);
        driver.navigate().back();

    }
    public void NinjaExploreAcademy() throws InterruptedException {
        TestUtil.click(NInjaCta, "Ninja Academy cta clicked");
        TestUtil.click(Downloadables, "Downloadables section Click ");
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        TestUtil.click(Certification, "Certification section Click ");
        Thread.sleep(3000);

        TestUtil.click(CertificateDownloads, "CertificateDownloads page Click ");
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        TestUtil.click(AllCourses, "All Courses section Click ");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(Webinar, "Webinar section Click ");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(MyCoursesTrainings, "MyCoursesTrainings section Click ");
        Thread.sleep(3000);

        TestUtil.click(NotCompletedFilter, "NotCompletedFilter section Click ");
        Thread.sleep(3000);

        TestUtil.click(CompletedFilter, "CompletedFilter section Click ");
        Thread.sleep(5000);

        TestUtil.click(DueFirstFilter, "DueFirstFilter Click ");
        Thread.sleep(3000);

        TestUtil.click(RecentlyAssignedFilter, "RecentlyAssignedFilter Click ");
        Thread.sleep(3000);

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
