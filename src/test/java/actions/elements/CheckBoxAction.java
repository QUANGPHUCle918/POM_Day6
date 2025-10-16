package actions.elements;

import CommonsAcsion.BasePage;
import interfaces.elements.CheckBoxPageInterface;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import static interfaces.elements.CheckBoxPageInterface.*;

public class CheckBoxAction  extends BasePage {
    WebDriver driver;

    public CheckBoxAction(WebDriver driver) {
        this.driver = driver;
    }

    public void expandAll() {
        waitForElementIsVisible(driver, EXPAND_ALL_BUTTON);
        clickToElement(driver, EXPAND_ALL_BUTTON);
    }

    public void selectNode(String nodeName) {
        waitForElementIsVisible(driver, NODE_BY_TEXT, nodeName);
        clickToElement(driver, NODE_BY_TEXT, nodeName);
    }

    public String getResultText() {
        return getTextElement(driver, RESULT_BOX).trim();
    }

    }

