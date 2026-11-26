package asserts;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

public class ApiAssert {

    @Step("Проверка статус-кода ответа: ожидается {expectedCode}")
    public static void assertStatusCode(Response response, int expectedCode) {
        Assertions.assertThat(response.statusCode())
                .as("Неверный статус-код ответа")
                .isEqualTo(expectedCode);
    }
}