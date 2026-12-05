package tests;

import data.DataGenerator;
import data.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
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

        $("h2").shouldHave(text("Личный кабинет"));
    }

    @Test
    void shouldShowErrorForBlockedUser() {
        UserDto user = DataGenerator.getBlockedUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldHave(text("Неверно указан логин или пароль"));
    }

    @Test
    void shouldShowErrorForInvalidLogin() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(DataGenerator.getWrongLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldHave(text("Неверно указан логин или пароль"));
    }

    @Test
    void shouldShowErrorForInvalidPassword() {
        UserDto user = DataGenerator.getRegisteredUser();

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(DataGenerator.getWrongPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]").shouldHave(text("Неверно указан логин или пароль"));
    }
}