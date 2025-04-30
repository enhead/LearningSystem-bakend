package com.ruanxie.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "intelligent.baidu-api")
@Data
public class BaiduApiPorperties {
    //AK
    private String APIKey;
    //SK
    private String secretKey;
    private String accessToken;
    // 课堂监测使用的人脸库中的用户组
    private String classDetectionGroupIdList;
}
