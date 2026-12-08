package com.qa.turtlemint.pages.Mint_Academy;

import com.qa.turtlemint.base.TestBase;
import com.qa.turtlemint.util.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoursesFunctinality  extends TestBase {

    @FindBy(xpath = " //span[normalize-space()='All Courses']")
    WebElement Allcourses;
    @FindBy(xpath = "//h4[text()='How to use Turtlemint Pro?']")
    WebElement HowtouseTurtlemintPro;
    @FindBy(xpath = "//h4[text()='Discover the Opportunities Feature on TurtlemintPro']")
    WebElement courseclick;


    public CoursesFunctinality() {
        PageFactory.initElements(driver, this);
    }

    public void ExploreAcademyCourses() throws InterruptedException {

        TestUtil.click(Allcourses, "All courses click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(HowtouseTurtlemintPro, "How to use TurtlemintPro click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(courseclick, "course click");
        Thread.sleep(3000);
        driver.navigate().back();

        TestUtil.click(courseclick, "course click");
        Thread.sleep(3000);
        driver.navigate().back();

    }
}
