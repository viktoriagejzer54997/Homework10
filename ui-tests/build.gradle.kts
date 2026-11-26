dependencies {
    implementation(project(":common"))
    implementation(project(":api-test")) // Подключаем API-модуль (проверьте, с 's' на конце или без, как называется папка)
    implementation("com.codeborne:selenide:7.0.2")
    implementation("io.qameta.allure:allure-selenide:2.24.0")
}

// Задача для запуска Smoke-прогона UI-тестов
tasks.register<Test>("uiSmokeTest") {
    useJUnitPlatform {
        includeTags("smoke")
    }
}