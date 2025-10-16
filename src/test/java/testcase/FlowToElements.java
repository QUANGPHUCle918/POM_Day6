package testcase;

import CommonsAcsion.BaseTest;
import actions.HomePageAction;
import actions.elements.CheckBoxAction;
import actions.elements.MenuLeftAction;
import actions.elements.RadioButtonAction;
import actions.elements.TextBoxActions;
import interfaces.form.FromPageInterface;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FlowToElements extends BaseTest {
    private WebDriver driver;
    private WebDriverWait wait;

    private HomePageAction homePage;
    private MenuLeftAction menuLeft;
    private TextBoxActions textBox;
    private CheckBoxAction checkBox;
    private RadioButtonAction radioButton;

    @BeforeMethod
    public void init() {
        driver = getBrowserDriver("chrome", "https://demoqa.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        homePage = new HomePageAction(driver);
        menuLeft = new MenuLeftAction(driver);
        textBox = new TextBoxActions(driver);
        checkBox = new CheckBoxAction(driver);
        radioButton = new RadioButtonAction(driver);
    }

    // ============ TEXT BOX TEST ============

    @Test(priority = 1, description = "DQ-TB-001 | Elements > Text Box | Positive E2E")
    public void DQ_TB_001_PositiveE2E() {
        homePage.clickOnMenu("Elements");
        menuLeft.clickOnMenuLeft("Text Box");

        textBox.enterFullName("Nguyen Van A");
        textBox.enterEmail("user@example.com");
        textBox.enterCurrentAddress("12 Nguyen Trai, HN");
        textBox.enterPermanentAddress("34 Le Loi, HCM");
        textBox.clickSubmitButton(FromPageInterface.SUBMIT_BUTTON);

        // Chờ kết quả xuất hiện
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output")));

        String result = textBox.getResult();
        System.out.println("\nResult: " + result);
    }

    @Test(priority = 2, description = "DQ-TB-002 | Elements > Text Box | Email sai định dạng → hiển thị lỗi, không có output")
    public void DQ_TB_002_NegativeEmail() {
        homePage.clickOnMenu("Elements");
        menuLeft.clickOnMenuLeft("Text Box");

        textBox.enterFullName("Nguyen Van A");
        textBox.enterEmail("user@");
        textBox.enterCurrentAddress("12 Nguyen Trai");
        textBox.enterPermanentAddress("34 Le Loi");
        textBox.clickSubmitButton(FromPageInterface.SUBMIT_BUTTON);

        String emailClass = textBox.getElementAttributeValue(driver, "//input[@id='userEmail']", "class");
        Assert.assertTrue(emailClass.contains("error") || emailClass.contains("invalid"),
                "Email sai định dạng nhưng ô email không hiển thị lỗi.");

        // Kiểm tra không hiển thị khối output
        boolean isOutputVisible = textBox.isDisplayElement(driver, "//div[@id='output']");
        Assert.assertFalse(isOutputVisible, "Không nên hiển thị output khi email sai định dạng.");
    }

    // ============ CHECK BOX TEST ============

    @Test(priority = 3, description = "DQ-CB-001 | Elements > Check Box | Positive Single Node")
    public void DQ_CB_001_SingleDesktop() {
        homePage.clickOnMenu("Elements");
        menuLeft.clickOnMenuLeft("Check Box");

        checkBox.expandAll();
        checkBox.selectNode("Desktop");

        // Chờ phần kết quả hiển thị
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));

        String result = checkBox.getResultText();
        System.out.println("\nResult: " + result);

        Assert.assertTrue(result.toLowerCase().contains("desktop"), "Kết quả không chứa từ 'desktop'");
    }

    @Test(priority = 4, description = "DQ-CB-002 | Elements > Check Box | Positive Parent Cascade")
    public void DQ_CB_002_ParentCascade() {
        homePage.clickOnMenu("Elements");
        menuLeft.clickOnMenuLeft("Check Box");

        checkBox.expandAll();
        checkBox.selectNode("Home");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));

        String result = checkBox.getResultText().toLowerCase();
        System.out.println("\nResult: " + result);

        Assert.assertTrue(result.contains("home"));
        Assert.assertTrue(result.contains("documents"));
        Assert.assertTrue(result.contains("downloads"));
    }

    // ============ RADIO BUTTON TEST ============

    @Test(priority = 5, description = "DQ-RB-001 | Elements > Radio Button | Positive Yes")
    public void DQ_RB_001_YesSelected() {
        homePage.clickOnMenu("Elements");
        menuLeft.clickOnMenuLeft("Radio Button");

        radioButton.clickRadio("yes");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("text-success")));

        String result = radioButton.getResultText();
        System.out.println("\nResult: " + result);

        Assert.assertTrue(result.contains("Yes"), "Kết quả không hiển thị 'Yes' như mong đợi");
    }
}
