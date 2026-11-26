package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.ProductDto;
import static io.restassured.RestAssured.given;

public class GoodsApi {

    @Step("API: Добавить новый товар")
    public Response addProduct(ProductDto product) {
        return given()
                .spec(RestApiBuilder.getAuthSpec())
                .body(product)
                .when()
                .post("/goods/add");
    }

    @Step("API: Добавить новый товар без авторизации")
    public Response addProductUnauth(ProductDto product) {
        return given()
                .spec(RestApiBuilder.getUnauthSpec())
                .body(product)
                .when()
                .post("/goods/add");
    }

    @Step("API: Получить товар по ID = {id}")
    public Response getProduct(int id) {
        return given()
                .spec(RestApiBuilder.getAuthSpec())
                .pathParam("id", id)
                .when()
                .get("/goods/{id}");
    }

    @Step("API: Обновить товар с ID = {id}")
    public Response updateProduct(int id, ProductDto product) {
        return given()
                .spec(RestApiBuilder.getAuthSpec())
                .pathParam("id", id)
                .body(product)
                .when()
                .patch("/goods/{id}");
    }

    @Step("API: Получить список всех товаров")
    public Response getAllProducts() {
        return given()
                .spec(RestApiBuilder.getAuthSpec())
                .when()
                .get("/goods/list");
    }

    @Step("API: Удалить товар с ID = {id}")
    public Response deleteProduct(int id) {
        return given()
                .spec(RestApiBuilder.getAuthSpec())
                .pathParam("id", id)
                .when()
                .delete("/goods/{id}");
    }
}