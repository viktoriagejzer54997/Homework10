import api.GoodsApi;
import asserts.ApiAssert;
import io.restassured.response.Response;
import models.ProductDto;
import net.datafaker.Faker;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.util.Locale;
import java.util.Random;

public class GoodsApiTest {
    private final GoodsApi goodsApi = new GoodsApi();
    private final Faker faker = new Faker(new Locale("ru"));
    private final Random random = new Random();

    @Test
    @Tag("smoke") // Помечаем основной жизненный цикл для Smoke-прогона
    void testFullProductLifecycle() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));

        // 1. Создание (200)
        Response postResponse = goodsApi.addProduct(product);
        ApiAssert.assertStatusCode(postResponse, 200);
        int productId = postResponse.jsonPath().getInt("data.id");

        // 2. Получение (200)
        Response getResponse = goodsApi.getProduct(productId);
        ApiAssert.assertStatusCode(getResponse, 200);

        // 3. Обновление (200)
        ProductDto updatedProduct = new ProductDto(faker.lorem().word(), product.getPrice());
        Response patchResponse = goodsApi.updateProduct(productId, updatedProduct);
        ApiAssert.assertStatusCode(patchResponse, 200);

        // 4. Список всех товаров (200)
        Response listResponse = goodsApi.getAllProducts();
        ApiAssert.assertStatusCode(listResponse, 200);

        // 5. Удаление (200)
        Response deleteResponse = goodsApi.deleteProduct(productId);
        ApiAssert.assertStatusCode(deleteResponse, 200);
    }

    @Test
    void testAddProduct400() {
        ProductDto invalidProduct = new ProductDto(faker.lorem().word(), random.nextInt(-100, -1));
        Response response = goodsApi.addProduct(invalidProduct);
        ApiAssert.assertStatusCode(response, 400);
    }

    @Test
    void testGetProduct404() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));
        int productId = goodsApi.addProduct(product).jsonPath().getInt("data.id");
        goodsApi.deleteProduct(productId);

        Response getResponse = goodsApi.getProduct(productId);
        ApiAssert.assertStatusCode(getResponse, 404);
    }

    @Test
    void testDeleteProduct404() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));
        int productId = goodsApi.addProduct(product).jsonPath().getInt("data.id");
        goodsApi.deleteProduct(productId);

        Response deleteResponse = goodsApi.deleteProduct(productId);
        ApiAssert.assertStatusCode(deleteResponse, 404);
    }

    @Test
    void patchProduct400() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));
        int productId = goodsApi.addProduct(product).jsonPath().getInt("data.id");

        // Отправляем null вместо имени
        ProductDto invalidUpdate = new ProductDto(null, product.getPrice());
        Response patchResponse = goodsApi.updateProduct(productId, invalidUpdate);
        ApiAssert.assertStatusCode(patchResponse, 400);
    }

    @Test
    void patchProduct404() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));
        int productId = goodsApi.addProduct(product).jsonPath().getInt("data.id");
        goodsApi.deleteProduct(productId);

        Response patchResponse = goodsApi.updateProduct(productId, product);
        ApiAssert.assertStatusCode(patchResponse, 404);
    }

    @Test
    void testPostList401() {
        ProductDto product = new ProductDto(faker.lorem().word(), random.nextInt(1, 100));
        Response postResponse = goodsApi.addProductUnauth(product);
        ApiAssert.assertStatusCode(postResponse, 401);
    }
}