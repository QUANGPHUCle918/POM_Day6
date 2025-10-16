package actions.elements;

import CommonsAcsion.BasePage;
import interfaces.elements.RadioButton;
import org.openqa.selenium.WebDriver;

public class RadioButtonAction extends BasePage {

    WebDriver driver;
    public RadioButtonAction(WebDriver driver) {
        this.driver = driver;
    }

    public void clickRadio(String label) {
        clickToElement(driver, RadioButton.RADIO_BY_LABEL, label);
    }

    public String getResultText() {
        return getTextElement(driver, RadioButton.OUTPUT_TEXT);
    }
    }

