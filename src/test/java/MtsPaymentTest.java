package by.mts.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Epic("Тестирование сайта МТС")
@Feature("Модуль онлайн-оплаты")
public class MtsPaymentTest {

    MainPage mainPage = new MainPage();

    @BeforeAll
    static void setupClass() {
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;

        System.setProperty("allure.results.directory", "target/allure-results");
    }

    @BeforeEach
    void setupTest() {
        mainPage.openPage();

        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();

        Selenide.refresh();
    }

    @Test
    @Story("Проверка UI-компонентов и плейсхолдеров на главной странице")
    @Description("Проверяем заголовок, логотипы, ссылки и корректность плейсхолдеров во всех вкладках.")
    public void testUiAndPlaceholders() {
        mainPage.verifyTitle();
        mainPage.verifyLogos();
        mainPage.verifyLink();
        mainPage.verifyPlaceholders();
    }

    @Test
    @Story("Проверка перехода в окно оплаты")

    @Description("Заполняем инпут валидным номером телефона, суммой и проверяем данные карты во фрейме.")
    public void testPaymentWorkflow() {
        String testPhoneNumber = "297777777";

        mainPage.fillFormAndSubmit(testPhoneNumber)
                .verifyPaymentWindowDetails(testPhoneNumber);
    }
}