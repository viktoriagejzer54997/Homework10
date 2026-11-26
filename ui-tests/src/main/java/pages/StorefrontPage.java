package pages;

import com.codeborne.selenide.Condition;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import static com.codeborne.selenide.Selenide.$x;

public class StorefrontPage {

    @Step("Перейти в админ-панель")
    public AdminPage goToAdmin() {
        $x("//div/a[@href='/admin']").click();
        return new AdminPage();
    }

    @Step("Добавить товар '{name}' с ценой {price} в корзину")
    public StorefrontPage addProductToCart(String name, int price) {
        $x("//div[@data-name='" + name + "'][@data-price='" + price + "']//button[@data-action='add-to-cart']").click();
        return this;
    }

    @Step("Добавить в корзину три первых товара с витрины и проверить сумму")
    public StorefrontPage addFirstThreeProductsAndCheckTotal() {
        $x("(//button[@data-action='add-to-cart'])").click();
        $x("(//button[@data-action='add-to-cart'])").click();
        $x("(//button[@data-action='add-to-cart'])").click();

        int price1 = Integer.parseInt($x("(//button[@data-action='add-to-cart'])").getAttribute("data-price"));
        int price2 = Integer.parseInt($x("(//button[@data-action='add-to-cart'])").getAttribute("data-price"));
        int price3 = Integer.parseInt($x("(//button[@data-action='add-to-cart'])").getAttribute("data-price"));
        int expectedTotal = price1 + price2 + price3;

        $x("//*[@id='open-cart-btn']").click();
        int actualTotal = Integer.parseInt($x("//span[@id='total-price']").getText());
        Assertions.assertEquals(expectedTotal, actualTotal, "Сумма в корзине не совпадает с ожидаемой!");
        return this;
    }

    @Step("Открыть корзину и оформить заказ")
    public StorefrontPage openCartAndMakeOrder() {
        $x("//*[@id='open-cart-btn']").click();
        $x("//*[@id='makeOrder']").click();
        return this;
    }

    @Step("Проверить уведомление об успешном заказе")
    public void checkOrderSuccessToast() {
        $x("//div[@class='toast' and text()='Заказ принят в обработку!']").shouldBe(Condition.visible);
    }

    @Step("Проверить, что товар '{productName}' отображается на витрине")
    public void checkProductVisible(String productName) {
        $x("//div[@class='product-card' and @data-name='" + productName + "']").shouldBe(Condition.visible);
    }
}