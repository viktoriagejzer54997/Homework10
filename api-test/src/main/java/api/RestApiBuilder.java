package api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static config.ConfigProvider.CONFIG;
import static io.restassured.RestAssured.basic;

public class RestApiBuilder {
    public static RequestSpecification getAuthSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(CONFIG.baseUrl())
                .setAuth(basic(CONFIG.adminLogin(), CONFIG.adminPassword()))
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();
    }

    // Спецификация без авторизации (для теста c 401)
    public static RequestSpecification getUnauthSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(CONFIG.baseUrl())
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();
    }
}