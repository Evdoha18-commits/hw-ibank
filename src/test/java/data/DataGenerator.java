package data;

import com.github.javafaker.Faker;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class DataGenerator {
    private DataGenerator() {
    }

    private static final Faker faker = new Faker();

    public static UserDto registerUser(String login, String password, String status) {
        UserDto user = new UserDto(login, password, status);

        given()
                .baseUri("http://localhost")
                .port(9999)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/system/users")
                .then()
                .statusCode(200);

        return user;
    }

    public static UserDto getRegisteredUser() {
        String login = faker.name().username();
        String password = faker.internet().password();
        return registerUser(login, password, "active");
    }

    public static UserDto getBlockedUser() {
        String login = faker.name().username();
        String password = faker.internet().password();
        return registerUser(login, password, "blocked");
    }

    // Неправильные данные теперь генерирует датагенератор, а не хардкод в тесте
    public static String getWrongLogin() {
        return "wrong_" + faker.name().username();
    }

    public static String getWrongPassword() {
        return "wrong_" + faker.internet().password();
    }
}