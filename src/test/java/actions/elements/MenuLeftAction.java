package actions.elements;

import CommonsAcsion.BasePage;
import interfaces.Commoninterface;
import org.openqa.selenium.WebDriver;

public class MenuLeftAction extends BasePage {
    WebDriver driver;

    public MenuLeftAction(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnMenuLeft(String menu) {
        highlightElement(driver, Commoninterface.ELEMENTS_MENU, menu);
        clickToElement(driver, Commoninterface.ELEMENTS_MENU, menu);
    }

}


