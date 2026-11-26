package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.$x;
import static config.ConfigProvider.CONFIG;

public class AdminPage {

    @Step("Авторизоваться в админке")
    public AdminPage login() {
        $x("//p/input[@type='text']").sendKeys(CONFIG.adminLogin());
        $x("//p/input[@type='password']").sendKeys(CONFIG.adminPassword());
        $x("//*[@type='submit']").click();
        return this;
    }

    @Step("Создать товар '{name}' с ценой {price}")
    public AdminPage createProduct(String name, int price) {
        $x("//div/input[@type='text']").sendKeys(name);
        $x("//div/input[@type='number']").sendKeys(String.valueOf(price));
        $x("//div/button[@id='add-btn']").click();
        return this;
    }

    @Step("Проверить уведомление об успешном добавлении товара")
    public AdminPage checkProductAddedToast() {
        $x("//div[@class='toast' and text()='Товар успешно добавлен!']").shouldBe(Condition.visible);
        return this;
    }

    @Step("Отредактировать название товара с '{oldName}' на '{newName}'")
    public AdminPage editProductName(String oldName, String newName) {
        Selenide.refresh();
        $x("//tr[td/input[@value='" + oldName + "']]//input[@type='text']").clear();
        $x("//tr[td/input[@value='" + oldName + "']]//input[@type='text']").sendKeys(newName);
        $x("//tr[td/input[@value='" + oldName + "']]//button[contains(@class, 'btn-upd')]").click();
        return this;
    }

    @Step("Вернуться на витрину")
    public StorefrontPage goToStorefront() {
        $x("//div/a[@href='/']").click();
        return new StorefrontPage();
    }
}