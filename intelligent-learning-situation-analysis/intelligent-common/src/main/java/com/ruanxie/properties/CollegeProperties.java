package com.ruanxie.properties;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "intelligent.college")
public class CollegeProperties {
    private String nowSchoolYear;
    private String nowTerm;
}
