package config;

import org.aeonbits.owner.Config;

@Config.Sources("classpath:config.properties")
public interface AppConfig extends Config {
    @Key("base.url")
    String baseUrl();

    @Key("admin.login")
    String adminLogin();

    @Key("admin.password")
    String adminPassword();
}