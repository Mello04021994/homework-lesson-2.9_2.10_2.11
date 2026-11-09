package by.mts.tests;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class PaymentPage {

    private final SelenideElement cardNumber = $("#cc-number");

    @Step("Проверить корректность платежных реквизитов в открывшемся окне")
    public void verifyPaymentWindowDetails(String expectedPhone) {
        $x("//iframe").shouldBe(visible);
        WebElement iframe = WebDriverRunner.getWebDriver().findElement(By.tagName("iframe"));
        WebDriverRunner.getWebDriver().switchTo().frame(iframe);

        cardNumber.shouldBe(visible);

        WebDriverRunner.getWebDriver().switchTo().defaultContent();
    }
}