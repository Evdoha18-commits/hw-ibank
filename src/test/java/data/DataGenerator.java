package data;

import com.github.javafaker.Faker;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class DataGenerator {
    private DataGenerator() {
    }

    private static final Faker faker = new Faker();

    // Создаём пользователя через API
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

    // Генерим рандомного активного пользователя и сразу регистрируем
    public static UserDto getRegisteredUser() {
        String login = faker.name().username();
        String password = faker.internet().password();
        return registerUser(login, password, "active");
    }

    // Генерим заблокированного
    public static UserDto getBlockedUser() {
        String login = faker.name().username();
        String password = faker.internet().password();
        return registerUser(login, password, "blocked");
    }
}