package by.mts.tests;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private final SelenideElement blockTitle = $x("//div[contains(@class, 'pay__wrapper')]//h2 | //section[contains(@class, 'pay')]//h2");
    private final SelenideElement partnersBlock = $x("//div[contains(@class, 'pay__partners')] | //ul[contains(@class, 'pay__partners')]");
    private final SelenideElement infoLink = $x("//a[contains(text(), 'Подробнее о сервисе') or contains(@href, 'online-pay')]");

    private final SelenideElement selectDropdown = $x("//div[contains(@class, 'select__header')] | //span[contains(@class, 'select__title')]");

    private final SelenideElement phoneInput = $x("//input[@id='connection-phone' or @placeholder='Номер телефона']");
    private final SelenideElement sumInput = $x("//input[@id='connection-sum' or @placeholder='Сумма']");
    private final SelenideElement continueButton = $x("//form[contains(@id, 'pay') or contains(@id, 'connection')]//button[contains(text(), 'Продолжить') or @type='submit']");

    @Step("Открыть главную страницу МТС")
    public MainPage openPage() {
        open("https://mts.by");

        if ($(".cookie.show").is(visible)) {
            $(".cookie.show button:last-child").click();
        } else if ($x("//button[contains(text(), 'Принять')]").is(visible)) {
            $x("//button[contains(text(), 'Принять')]").click();
        }
        return this;
    }

    @Step("Проверить заголовок блока")
    public void verifyTitle() {
        blockTitle.shouldHave(text("Онлайн пополнение без комиссии"));
    }

    @Step("Проверить логотипы платежных систем")
    public void verifyLogos() {
        partnersBlock.$$("img").shouldBe(CollectionCondition.sizeGreaterThan(0)).forEach(img -> img.shouldBe(visible));
    }

    @Step("Проверить ссылку 'Подробнее о сервисе'")
    public void verifyLink() {
        infoLink.shouldBe(visible).shouldBe(enabled);
    }

    @Step("Проверить подсказки (плейсхолдеры) полей ввода")
    public void verifyPlaceholders() {
        phoneInput.shouldBe(visible).shouldHave(attribute("placeholder", "Номер телефона"));
        sumInput.shouldBe(visible).shouldHave(attribute("placeholder", "Сумма"));
    }

    @Step("Заполнить форму 'Услуги связи' и нажать 'Продолжить'")
    public PaymentPage fillFormAndSubmit(String phone) {
        phoneInput.shouldBe(visible).setValue(phone);
        sumInput.shouldBe(visible).setValue("10");
        continueButton.shouldBe(enabled).click();
        return new PaymentPage();
    }
}