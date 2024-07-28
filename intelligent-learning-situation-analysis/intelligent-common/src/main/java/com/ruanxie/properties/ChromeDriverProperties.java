package com.ruanxie.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "webdriver.chrome")
public class ChromeDriverProperties {
    private String driverPath;
}
