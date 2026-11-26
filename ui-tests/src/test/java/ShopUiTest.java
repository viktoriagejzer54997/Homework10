import api.GoodsApi;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import models.ProductDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.StorefrontPage;
import static config.ConfigProvider.CONFIG;

public class ShopUiTest {
    private Integer productToDeleteId = null;
    private final GoodsApi goodsApi = new GoodsApi();
    private final StorefrontPage storefrontPage = new StorefrontPage();

    @BeforeAll
    static void initAllure() {
        // Подключаем листенер для скриншотов и шагов Selenide в Allure
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @BeforeEach
    void setup() {
        Selenide.open(CONFIG.baseUrl());
    }

    @AfterEach
    void tearDown() {
        // Требование 3.6: удаляем тестовые данные через API после теста
        if (productToDeleteId != null) {
            goodsApi.deleteProduct(productToDeleteId);
            productToDeleteId = null;
        }
    }

    // 3.1. Добавить три единицы товара в корзину и оплатить их
    @Test
    @Tag("smoke")
    void task3_1() {
        String productName = "Товар_" + (int) (Math.random() * 10000);
        int price = 50;

        storefrontPage.goToAdmin()
                .login()
                .createProduct(productName, price)
                .goToStorefront()
                .addProductToCart(productName, price)
                .addProductToCart(productName, price)
                .addProductToCart(productName, price)
                .openCartAndMakeOrder()
                .checkOrderSuccessToast();
    }

    // 3.2. Добавить в корзину несколько разных товаров и проверить общую цену
    @Test
    @Tag("smoke")
    void task3_2() {
        storefrontPage.addFirstThreeProductsAndCheckTotal();
    }

    // 3.3. Войти в админку и добавить товар. Проверить уведомление
    @Test
    void task3_3() {
        String productName = "Товар_" + (int) (Math.random() * 10000);

        storefrontPage.goToAdmin()
                .login()
                .createProduct(productName, 350)
                .checkProductAddedToast();
    }

    // 3.4 + 3.5 + 3.6. Генерация данных через API, редактирование в админке, проверка на витрине и удаление в @AfterEach
    @Test
    void task3_4() {
        int randomNumber = (int) (Math.random() * 10000);
        String initialName = "API_Товар_" + randomNumber;
        String newName = "Картофель_" + randomNumber;

        // 3.5. Генерируем товар через API
        ProductDto newProduct = new ProductDto(initialName, 200);
        productToDeleteId = goodsApi.addProduct(newProduct).jsonPath().getInt("data.id");

        // Редактируем через UI и проверяем
        storefrontPage.goToAdmin()
                .login()
                .editProductName(initialName, newName)
                .goToStorefront()
                .checkProductVisible(newName);
    }
}