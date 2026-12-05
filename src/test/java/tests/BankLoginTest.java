package tests;

import data.DataGenerator;
import data.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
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

        // "Личный кабинет" в Unicode escape
        $("h2").shouldHave(text("\u041B\u0438\u0447\u043D\u044B\u0439 \u043A\u0430\u0431\u0438\u043D\u0435\u0442"));
    }

    @Test
    void shouldShowErrorForBlockedUser() {
        UserDto user = DataGenerator.getBlockedUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        // Для заблокированного пользователя ДРУГОЙ текст ошибки!
        // "Ошибка! Пользователь заблокирован" в Unicode escape
        $("[data-test-id=error-notification]").shouldHave(text("\u041F\u043E\u043B\u044C\u0437\u043E\u0432\u0430\u0442\u0435\u043B\u044C \u0437\u0430\u0431\u043B\u043E\u043A\u0438\u0440\u043E\u0432\u0430\u043D"));
    }

    @Test
    void shouldShowErrorForInvalidLogin() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(DataGenerator.getWrongLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        // "Неверно указан логин или пароль" в Unicode escape
        $("[data-test-id=error-notification]").shouldHave(text("\u041D\u0435\u0432\u0435\u0440\u043D\u043E \u0443\u043A\u0430\u0437\u0430\u043D \u043B\u043E\u0433\u0438\u043D \u0438\u043B\u0438 \u043F\u0430\u0440\u043E\u043B\u044C"));
    }

    @Test
    void shouldShowErrorForInvalidPassword() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(DataGenerator.getWrongPassword());
        $("[data-test-id=action-login]").click();

        // "Неверно указан логин или пароль" в Unicode escape
        $("[data-test-id=error-notification]").shouldHave(text("\u041D\u0435\u0432\u0435\u0440\u043D\u043E \u0443\u043A\u0430\u0437\u0430\u043D \u043B\u043E\u0433\u0438\u043D \u0438\u043B\u0438 \u043F\u0430\u0440\u043E\u043B\u044C"));
    }
}