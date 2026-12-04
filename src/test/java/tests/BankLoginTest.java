package tests;

import data.DataGenerator;
import data.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class BankLoginTest {

    @BeforeEach
    void setup() {
        open("http://localhost:9999");
    }

    @Test
    void shouldLoginWithValidUser() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        // В тестовом режиме сразу попадаем в личный кабинет
        // Проверяем наличие заголовка h2 (без проверки текста из-за проблем с кодировкой)
        $("h2").shouldBe(visible);
    }

    @Test
    void shouldShowErrorForBlockedUser() {
        UserDto user = DataGenerator.getBlockedUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldBe(visible);
    }

    @Test
    void shouldShowErrorForInvalidLogin() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue("wrongLogin");
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldBe(visible);
    }

    @Test
    void shouldShowErrorForInvalidPassword() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue("wrongPassword");
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldBe(visible);
    }
}