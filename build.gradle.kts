plugins {
    java
    id("io.qameta.allure") version "4.3.1" apply false
}

allprojects {
    group = "com.smartshop"
    version = "1.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "io.qameta.allure")

    repositories {
        mavenCentral()
    }

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(26))
        }
    }

    dependencies {
        implementation("org.junit.jupiter:junit-jupiter:5.10.0")
        implementation("org.assertj:assertj-core:3.24.2")
        implementation("io.qameta.allure:allure-junit5:2.24.0")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    }

    tasks.test {
        useJUnitPlatform()
    }

}