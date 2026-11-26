plugins {
    `java-library`
}

dependencies {
    api(project(":common"))
    api("io.rest-assured:rest-assured:5.3.2")
    implementation("io.qameta.allure:allure-rest-assured:2.24.0")
}

// Задача для запуска Smoke-прогона API-тестов
tasks.register<Test>("apiSmokeTest") {
    useJUnitPlatform {
        includeTags("smoke")
    }
}